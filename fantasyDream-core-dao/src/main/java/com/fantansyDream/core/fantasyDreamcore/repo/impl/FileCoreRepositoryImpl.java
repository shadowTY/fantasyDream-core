package com.fantansyDream.core.fantasyDreamcore.repo.impl;

import com.alibaba.fastjson2.JSON;
import com.alibaba.nacos.common.utils.CollectionUtils;
import com.fantansyDream.core.fantasyDreamcore.DO.FileInfoDO;
import com.fantansyDream.core.fantasyDreamcore.entity.FileInfoEntity;
import com.fantansyDream.core.fantasyDreamcore.mapper.FileCoreMapper;
import com.fantansyDream.core.fantasyDreamcore.repo.FileCoreRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
@Slf4j
public class FileCoreRepositoryImpl implements FileCoreRepository {

    @Autowired
    private FileCoreMapper fileCoreMapper;


    @Override
    public FileInfoEntity selectById(Integer id) {
        log.info("test----- id is {}", id);
        FileInfoDO fileInfoDO = fileCoreMapper.selectById(id);
        log.info("test---- fileInfoDO is {}", JSON.toJSONString(fileInfoDO));
        return FileInfoEntity.covertFromFileInfoDO(fileInfoDO);
    }

    @Override
    public Integer insert(FileInfoEntity entity) {
        FileInfoDO fileInfoDO = FileInfoEntity.convert2FileInfoDO(entity);
        return fileCoreMapper.insert(fileInfoDO);
    }

    @Override
    public List<FileInfoEntity> selectByOwnerId(String userId) {
        List<FileInfoEntity> fileInfoEntities = new ArrayList<>();
        Map<String, Object> map = new HashMap<>();
        map.put("owner", userId);
        List<FileInfoDO> fileInfoDOS = fileCoreMapper.selectByMap(map);
        if (CollectionUtils.isNotEmpty(fileInfoDOS)) {
            fileInfoDOS.forEach(e -> {
                FileInfoEntity entity = FileInfoEntity.covertFromFileInfoDO(e);
                fileInfoEntities.add(entity);
            });
        }
        return fileInfoEntities;
    }
}
