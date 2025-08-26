package com.fantansyDream.core.fantasyDreamcore.service;

import com.fantansyDream.core.fantasyDreamcore.entity.MessageInfoEntity;

import java.util.List;

public interface MessageInfoService {

    Integer insert(MessageInfoEntity entity);

    void insertBatch(List<MessageInfoEntity> entities);

    void batchUpdateSendingStatus(List<MessageInfoEntity> messageInfoEntities, String sendingStatus);

    void updateSendingStatus(String id, String code);

    MessageInfoEntity selectById(String messageInfoId);

    void updateDeadCountById(String messageInfoId, int i);

    MessageInfoEntity selectByMessageGroupIdAndSendingUserId(String messageGroupId, String userId);
}
