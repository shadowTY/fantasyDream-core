package com.fantansyDream.core.fantasyDreamcore.entity;

import com.fantansyDream.core.fantasyDreamcore.DO.MessageInfoDO;
import lombok.Data;

import java.util.Date;
import java.util.Objects;

@Data
public class MessageInfoEntity {

    /**
     *  主键id
     */
    public String id;

    /**
     *  发送对象用户id
     */
    public String sendingUserId;

    /**
     *  发送人用户id
     */
    public String senderId;

    /**
     *  发送信息
     */
    public String messageInfo;

    /**
     *  发送状态
     *  com.fantansyDream.core.fantasyDreamcore.service.enums.MessageSendingStatus
     */
    public String sendingStatus;

    /**
     *  发送时间
     */
    public Date sendingTime;

    /**
     *  进入死信队列的次数
     */
    public Integer DeadCount;

    /**
     *  消息分组id
     */
    public String MessageGroupId;

    public static MessageInfoDO convert2MessageInfoDO(MessageInfoEntity entity) {
        MessageInfoDO messageInfoDO = new MessageInfoDO();
        if (Objects.nonNull(entity)) {
            messageInfoDO.setId(entity.getId());
            messageInfoDO.setSenderId(entity.getSenderId());
            messageInfoDO.setSendingUserId(entity.getSendingUserId());
            messageInfoDO.setMessageInfo(entity.getMessageInfo());
            messageInfoDO.setSendingStatus(entity.getSendingStatus());
            messageInfoDO.setDeadCount(entity.getDeadCount());
            messageInfoDO.setSendingTime(entity.getSendingTime());
            messageInfoDO.setMessageGroupId(entity.getMessageGroupId());
        }
        return messageInfoDO;
    }

    public static MessageInfoEntity convertFromMessageInfoDO(MessageInfoDO messageInfoDO) {
        MessageInfoEntity entity = new MessageInfoEntity();
        if (Objects.nonNull(messageInfoDO)) {
            entity.setId(messageInfoDO.getId());
            entity.setSenderId(messageInfoDO.getSenderId());
            entity.setSendingUserId(messageInfoDO.getSendingUserId());
            entity.setMessageInfo(messageInfoDO.getMessageInfo());
            entity.setSendingStatus(messageInfoDO.getSendingStatus());
            entity.setDeadCount(messageInfoDO.getDeadCount());
            entity.setSendingTime(messageInfoDO.getSendingTime());
            entity.setMessageGroupId(messageInfoDO.getMessageGroupId());
        }
        return entity;
    }
}
