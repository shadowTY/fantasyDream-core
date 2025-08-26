package com.fantansyDream.core.fantasyDreamcore.DO;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@TableName("message_info")
@Data
public class MessageInfoDO {

    /**
     *  主键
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
     *  进入私信队列次数
     */
    public Integer DeadCount;

    /**
     *  消息分组id
     */
    public String messageGroupId;
}
