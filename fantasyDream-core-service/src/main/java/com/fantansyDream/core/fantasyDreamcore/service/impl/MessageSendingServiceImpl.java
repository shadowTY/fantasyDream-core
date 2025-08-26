package com.fantansyDream.core.fantasyDreamcore.service.impl;

import com.fantansyDream.core.fantasyDreamcore.entity.MessageInfoEntity;
import com.fantansyDream.core.fantasyDreamcore.service.MessageInfoService;
import com.fantansyDream.core.fantasyDreamcore.service.MessageSendingService;
import com.fantansyDream.core.fantasyDreamcore.service.entity.UserInfoEntity;
import com.fantansyDream.core.fantasyDreamcore.service.enums.MessageSendingStatus;
import com.fantansyDream.core.fantasyDreamcore.service.rabbitMq.WorkNotificationProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class MessageSendingServiceImpl implements MessageSendingService {

    @Autowired
    private WorkNotificationProducer workNotificationProducer;

    @Autowired
    private MessageInfoService messageInfoService;

    @Async
    @Override
    public CompletableFuture<String> notifyNewUploadAsync(UserInfoEntity userInfoEntity, List<MessageInfoEntity> messageInfoEntities) {
        String messageInfo = messageInfoEntities.get(0).getMessageInfo();

        messageInfoEntities.forEach(e -> workNotificationProducer.sendNewWorkNotification(userInfoEntity.getUserId(), e.getId(), messageInfo));

        // 修改消息表中的消息数据的状态为发送中
        messageInfoService.batchUpdateSendingStatus(messageInfoEntities, MessageSendingStatus.IN_PROCESS.getCode());

        return CompletableFuture.completedFuture("消息已发送");
    }
}
