package com.fantansyDream.core.fantasyDreamcore.service;

import com.fantansyDream.core.fantasyDreamcore.entity.FileInfoEntity;
import org.springframework.web.multipart.MultipartFile;

public interface FileCoreService {

    FileInfoEntity selectById(Integer id);

    String uploadMultipartFile(MultipartFile file, String userId);
}
