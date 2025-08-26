package com.fantansyDream.core.fantasyDreamcore.service.entity;

import com.fantansyDream.core.fantasyDreamcore.entity.FileInfoEntity;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class MultipartFileInfoEntity {

    private MultipartFile file;

    private FileInfoEntity entity;

    private String userId;
}
