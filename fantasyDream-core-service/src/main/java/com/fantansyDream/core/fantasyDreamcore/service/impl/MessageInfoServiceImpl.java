package com.fantansyDream.core.fantasyDreamcore.service.impl;

import com.fantansyDream.core.fantasyDreamcore.repo.MessageInfoRepository;
import com.fantansyDream.core.fantasyDreamcore.service.MessageInfoService;
import com.fantansyDream.core.fantasyDreamcore.entity.MessageInfoEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageInfoServiceImpl implements MessageInfoService {

    @Autowired
    private MessageInfoRepository messageInfoRepository;


    @Override
    public Integer insert(MessageInfoEntity entity) {
        // todo 将消息插入消息表
        return 0;
    }

    @Override
    public void insertBatch(List<MessageInfoEntity> entities) {
        messageInfoRepository.insertBatch(entities);
    }

    @Override
    public void batchUpdateSendingStatus(List<MessageInfoEntity> messageInfoEntities, String status) {
        messageInfoRepository.batchUpdateSendingStatus(messageInfoEntities, status);
    }

    @Override
    public void updateSendingStatus(String id, String code) {
        messageInfoRepository.updateSendingStatus(id, code);
    }

    @Override
    public MessageInfoEntity selectById(String messageInfoId) {
        return messageInfoRepository.selectById(messageInfoId);
    }

    @Override
    public void updateDeadCountById(String messageInfoId, int deadCount) {
        messageInfoRepository.updateDeadCountById(messageInfoId, deadCount);
    }

    @Override
    public MessageInfoEntity selectByMessageGroupIdAndSendingUserId(String messageGroupId, String userId) {
        return messageInfoRepository.selectByMessageGroupIdAndSendingUserId(messageGroupId, userId);
    }
}
