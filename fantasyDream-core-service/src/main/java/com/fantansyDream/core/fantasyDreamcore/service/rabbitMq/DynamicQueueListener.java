package com.fantansyDream.core.fantasyDreamcore.service.rabbitMq;

import com.alibaba.fastjson2.JSON;
import com.fantansyDream.core.fantasyDreamcore.entity.MessageInfoEntity;
import com.fantansyDream.core.fantasyDreamcore.service.MessageInfoService;
import com.fantansyDream.core.fantasyDreamcore.service.UserService;
import com.fantansyDream.core.fantasyDreamcore.service.entity.UserInfoEntity;
import com.fantansyDream.core.fantasyDreamcore.service.enums.MessageSendingStatus;
import com.rabbitmq.client.Channel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.listener.api.ChannelAwareMessageListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.util.Objects;

@Slf4j
@Component
public class DynamicQueueListener implements ChannelAwareMessageListener {

    @Autowired
    private UserService userService;

    @Autowired
    private MessageInfoService messageInfoService;

    @Override
    @Transactional
    public void onMessage(Message message, Channel channel) {
        log.info("test----动态消费队列收到消息");

        // 确认消息已消费， 并将其从队列中删除
        try {
            Long deliveryTag = (Long) message.getMessageProperties().getDeliveryTag(); // 获取消息投递标签
            String senderUserId = message.getMessageProperties().getHeader("senderUserId");
            log.info("c.f.c.f.s.r.WorkNotificationConsumer.handleFanNotification 收到消息：{}", JSON.toJSONString(message));
            // 获取当前用户信息
            UserInfoEntity userInfoFromSession = userService.getUserInfoFromSession();
            if (!userInfoFromSession.getSubscriberUsers().contains(senderUserId)) {
                channel.basicReject(deliveryTag, true);
            }

            // 获取当前消息id
            String messageInfoId = message.getMessageProperties().getHeader("messageInfoId");

            log.info("c.f.c.f.s.r.WorkNotificationConsumer.consumerMessage 用户：{} 收到信息：{}", JSON.toJSONString(userInfoFromSession), message);
            MessageInfoEntity entity = messageInfoService.selectById(messageInfoId);
            String messageGroupId = entity.getMessageGroupId();
            MessageInfoEntity messageInfoEntity = messageInfoService.selectByMessageGroupIdAndSendingUserId(messageGroupId, userInfoFromSession.getUserId());
            if (Objects.equals(messageInfoEntity.getSendingStatus(), MessageSendingStatus.OVER.getCode())) {
                channel.basicReject(deliveryTag, false);
            } else {
                messageInfoService.updateSendingStatus(messageInfoEntity.getId(), MessageSendingStatus.OVER.getCode());
                channel.basicAck(deliveryTag, false);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
