package com.fantansyDream.core.fantasyDreamcore.service.rabbitMq;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class WorkNotificationProducer {

    @Autowired
    private RabbitTemplate rabbitTemplate;


    /**
     *  发送通知
     * @param message 信息
     */
    public void sendNewWorkNotification(String userId, String messageInfoId, String message) {
        // 发送时附加消息头（fanId）
        rabbitTemplate.convertAndSend("dynamic.topic", "user." + userId, message,
                msg -> {
                    msg.getMessageProperties().setHeader("messageInfoId", messageInfoId);
                    msg.getMessageProperties().setHeader("senderUserId", userId);
                    msg.getMessageProperties().setHeader("message", message);
                    return msg;
                });
    }

}


