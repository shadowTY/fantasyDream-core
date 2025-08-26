package com.fantansyDream.core.fantasyDreamcore.repo;

import com.fantansyDream.core.fantasyDreamcore.entity.MessageInfoEntity;

import java.util.List;

public interface MessageInfoRepository {

    void insertBatch(List<MessageInfoEntity> entities);

    void batchUpdateSendingStatus(List<MessageInfoEntity> messageInfoEntities, String status);

    void updateSendingStatus(String id, String code);

    MessageInfoEntity selectById(String messageInfoId);

    void updateDeadCountById(String messageInfoId, int deadCount);

    MessageInfoEntity selectByMessageGroupIdAndSendingUserId(String messageGroupId, String userId);
}
