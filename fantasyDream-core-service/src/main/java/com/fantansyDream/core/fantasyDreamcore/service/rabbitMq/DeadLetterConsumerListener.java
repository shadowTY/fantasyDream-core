package com.fantansyDream.core.fantasyDreamcore.service.rabbitMq;

import com.fantansyDream.core.fantasyDreamcore.entity.MessageInfoEntity;
import com.fantansyDream.core.fantasyDreamcore.service.MessageInfoService;
import com.fantansyDream.core.fantasyDreamcore.service.enums.MessageSendingStatus;
import com.rabbitmq.client.Channel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Objects;

@Slf4j
@Component
public class DeadLetterConsumerListener {

    @Autowired
    private MessageInfoService messageInfoService;

    @Autowired
    private WorkNotificationProducer workNotificationProducer;

    /**
     *  最大进入死信队列次数
     */
    public static final Integer MAX_DEAD_COUNT = 2;

    @RabbitListener(queues = "dlx-queue")
    public void onMessage(Message message, Channel channel) throws IOException {
        log.info("test---- 死信队列收到消息");
        try {
            // 获取当前消息id
            String messageInfoId = message.getMessageProperties().getHeader("messageInfoId");
            MessageInfoEntity messageInfoEntity = messageInfoService.selectById(messageInfoId);
            if (Objects.equals(messageInfoEntity.getDeadCount(), MAX_DEAD_COUNT)) {
                messageInfoService.updateSendingStatus(messageInfoId, MessageSendingStatus.DEAD.getCode());
            }
            Integer deadCount = messageInfoEntity.getDeadCount();
            // 进入死信队列次数加1
            messageInfoService.updateDeadCountById(messageInfoId, deadCount + 1);

            String  messageInfo = message.getMessageProperties().getHeader("message");
            String senderUserId = message.getMessageProperties().getHeader("senderUserId");
            // 将消息重新发送至消费队列
            workNotificationProducer.sendNewWorkNotification(senderUserId, messageInfoId, messageInfo);

            // 确认消息（从死信队列删除）
            channel.basicAck(message.getMessageProperties().getDeliveryTag(), false);
        } catch (Exception e) {
            // 拒绝消息（防止重复处理）
            channel.basicReject(message.getMessageProperties().getDeliveryTag(), false);
        }
    }
}
