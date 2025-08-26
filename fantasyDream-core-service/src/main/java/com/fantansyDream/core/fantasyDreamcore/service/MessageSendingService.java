package com.fantansyDream.core.fantasyDreamcore.service;

import com.fantansyDream.core.fantasyDreamcore.entity.MessageInfoEntity;
import com.fantansyDream.core.fantasyDreamcore.service.entity.UserInfoEntity;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public interface MessageSendingService {


    CompletableFuture<String> notifyNewUploadAsync(UserInfoEntity userInfoEntity, List<MessageInfoEntity> messageInfoEntities);
}
