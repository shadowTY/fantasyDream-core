package com.fantansyDream.core.fantasyDreamcore.repo;


import com.fantansyDream.core.fantasyDreamcore.entity.FileInfoEntity;

import java.util.List;

public interface FileCoreRepository {

    FileInfoEntity selectById(Integer id);

    Integer insert(FileInfoEntity entity);

    List<FileInfoEntity> selectByOwnerId(String userId);
}
