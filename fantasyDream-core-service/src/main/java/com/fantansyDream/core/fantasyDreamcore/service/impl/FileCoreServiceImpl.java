package com.fantansyDream.core.fantasyDreamcore.service.impl;

import cn.hutool.core.io.FileTypeUtil;
import com.alibaba.nacos.common.utils.CollectionUtils;
import com.fantansyDream.core.fantasyDreamcore.entity.FileInfoEntity;
import com.fantansyDream.core.fantasyDreamcore.repo.FileCoreRepository;
import com.fantansyDream.core.fantasyDreamcore.service.*;
import com.fantansyDream.core.fantasyDreamcore.service.entity.FansUserInfoEntity;
import com.fantansyDream.core.fantasyDreamcore.entity.MessageInfoEntity;
import com.fantansyDream.core.fantasyDreamcore.service.entity.MultipartFileInfoEntity;
import com.fantansyDream.core.fantasyDreamcore.service.entity.UserInfoEntity;
import com.fantansyDream.core.fantasyDreamcore.service.enums.MessageSendingStatus;
import com.fantansyDream.core.fantasyDreamcore.service.factory.FileAnalysisFactory;
import com.fantansyDream.core.fantasyDreamcore.service.rabbitMq.DynamicQueueService;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class FileCoreServiceImpl implements FileCoreService {

    public static final String UPLOAD_MULTIPART_FILE_SCENE = "uploadMultipartFile";

    public static final Long leaseTime = 60 * 1000L;

    @Autowired
    private FileCoreRepository fileCoreRepository;

    @Autowired
    private RedissonClient redissonClient;

    @Autowired
    private UserService userService;

    @Autowired
    private MessageSendingService messageSendingService;

    @Autowired
    private MessageInfoService messageInfoService;

    @Autowired
    private FileAnalysisFactory fileAnalysisFactory;

    @Autowired
    private DynamicQueueService dynamicQueueService;



    @Override
    public FileInfoEntity selectById(Integer id) {
        return fileCoreRepository.selectById(id);
    }

    @Override
    public String uploadMultipartFile(MultipartFile file, String userId) {
        log.info("c.f.c.f.s.i.FileCoreServiceImpl.uploadMultipartFile start userId is {}", userId);
        // 加锁 同一个用户在同一时间只能调用一次该接口
        String lockKey = UPLOAD_MULTIPART_FILE_SCENE + "_" + userId;
        RLock lock = redissonClient.getLock(lockKey);
        try {
            boolean tryLock = lock.tryLock(0, leaseTime, TimeUnit.MILLISECONDS);
            if (tryLock) {
                return handleBusinessLogic(file, userId);
            } else {
                throw new RuntimeException("锁获取失败， 请稍后重试");
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            if (lock.isLocked()) {
                lock.unlock();
            }
        }
    }

    private String handleBusinessLogic(MultipartFile file, String userId) {
        // 检查文件格式 txt png mp4
        try(InputStream is = file.getInputStream()) {
            String type = FileTypeUtil.getType(is);
            FileHandlerPipeService pipeService = fileAnalysisFactory.createPipeService(type);
            MultipartFileInfoEntity entity = new MultipartFileInfoEntity();
            entity.setFile(file);
            FileInfoEntity fileInfoEntity = new FileInfoEntity();
            fileInfoEntity.setFileType(type);
            fileInfoEntity.setOwner(userId);
            entity.setEntity(fileInfoEntity);
            entity.setUserId(userId);
            pipeService.execute(entity);

            // 获取该用户信息
            UserInfoEntity userInfoEntity = userService.selectByUserId(userId);

            // 创建队列，开启监听
            dynamicQueueService.createAndListenQueue(userId);

            // 将上传记录写入到Mysql
            fileCoreRepository.insert(entity.getEntity());

            // 构建消息体
            List<MessageInfoEntity> messageInfoEntities = buildMessageInfoEntities(userId, userInfoEntity, entity);
            // 将需要发送的消息记录到消息表
            messageInfoService.insertBatch(messageInfoEntities);

            // 异步通知订阅用户 该用户已上传新文件
            messageSendingService.notifyNewUploadAsync(userInfoEntity, messageInfoEntities);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return "success";
    }


    @NotNull
    private static List<MessageInfoEntity> buildMessageInfoEntities(String userId, UserInfoEntity userInfoEntity, MultipartFileInfoEntity entity) {
        List<MessageInfoEntity> messageInfoEntities = new ArrayList<>();
        List<FansUserInfoEntity> fansUserInfoEntities = userInfoEntity.getFansUserInfoEntities();
        String messageGroupId = UUID.randomUUID() + "_" + userId;
        if (CollectionUtils.isNotEmpty(fansUserInfoEntities)) {
            fansUserInfoEntities.forEach(e -> {
                MessageInfoEntity messageInfoEntity = new MessageInfoEntity();
                messageInfoEntity.setId(String.valueOf(UUID.randomUUID()));
                messageInfoEntity.setSendingUserId(e.getUserId());
                messageInfoEntity.setSenderId(userId);
                messageInfoEntity.setSendingStatus(MessageSendingStatus.READY.getCode());
                messageInfoEntity.setDeadCount(0);
                messageInfoEntity.setMessageGroupId(messageGroupId);
                String message = userInfoEntity.getUserName() + "上传了新作品：" + entity.getEntity().getFileName();
                messageInfoEntity.setMessageInfo(message);
                messageInfoEntities.add(messageInfoEntity);
            });
        }
        return messageInfoEntities;
    }
}
