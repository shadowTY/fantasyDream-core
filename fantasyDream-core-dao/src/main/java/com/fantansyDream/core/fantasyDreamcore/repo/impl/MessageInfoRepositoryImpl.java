package com.fantansyDream.core.fantasyDreamcore.repo.impl;

import com.alibaba.nacos.common.utils.CollectionUtils;
import com.fantansyDream.core.fantasyDreamcore.DO.MessageInfoDO;
import com.fantansyDream.core.fantasyDreamcore.mapper.MessageInfoMapper;
import com.fantansyDream.core.fantasyDreamcore.entity.MessageInfoEntity;
import com.fantansyDream.core.fantasyDreamcore.repo.MessageInfoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Repository
public class MessageInfoRepositoryImpl implements MessageInfoRepository {

    @Autowired
    private MessageInfoMapper messageInfoMapper;

    @Override
    public void insertBatch(List<MessageInfoEntity> entities) {
        if (CollectionUtils.isEmpty(entities)) {
            return;
        }

        List<MessageInfoDO> messageInfoDOS = new ArrayList<>();
        entities.forEach(e -> messageInfoDOS.add(MessageInfoEntity.convert2MessageInfoDO(e)));
        messageInfoMapper.insertBatch(messageInfoDOS);

    }

    @Override
    public void batchUpdateSendingStatus(List<MessageInfoEntity> messageInfoEntities, String status) {
        if (CollectionUtils.isEmpty(messageInfoEntities)) {
            return;
        }
        List<MessageInfoDO> messageInfoDOS = new ArrayList<>();
        messageInfoEntities.forEach(e -> messageInfoDOS.add(MessageInfoEntity.convert2MessageInfoDO(e)));
        messageInfoMapper.batchUpdateSendingStatus(messageInfoDOS, status);
    }

    @Override
    public void updateSendingStatus(String id, String code) {
        messageInfoMapper.updateSendingStatus(id, code);
    }

    @Override
    public MessageInfoEntity selectById(String messageInfoId) {
        MessageInfoDO messageInfoDO = messageInfoMapper.selectById(messageInfoId);
        return MessageInfoEntity.convertFromMessageInfoDO(messageInfoDO);
    }

    @Override
    public void updateDeadCountById(String messageInfoId, int deadCount) {
        messageInfoMapper.updateDeadCountById(messageInfoId, deadCount);
    }

    @Override
    public MessageInfoEntity selectByMessageGroupIdAndSendingUserId(String messageGroupId, String userId) {
        MessageInfoDO messageInfoDO = messageInfoMapper.selectByMessageGroupIdAndSendingUserId(messageGroupId, userId);
        return MessageInfoEntity.convertFromMessageInfoDO(messageInfoDO);
    }
}

