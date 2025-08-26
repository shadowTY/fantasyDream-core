package com.fantansyDream.core.fantasyDreamcore.service.pipe;

import com.fantansyDream.core.fantasyDreamcore.entity.FileInfoEntity;
import com.fantansyDream.core.fantasyDreamcore.service.entity.MultipartFileInfoEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@Service("fileIdGenerateProcessor")
public class FileIdGenerateProcessor implements FileProcessor {

    @Override
    public void process(MultipartFileInfoEntity entity) {
        MultipartFile file = entity.getFile();
        String userId = entity.getUserId();
        FileInfoEntity fileInfoEntity = entity.getEntity();
        String newFileId = userId + "_" + UUID.randomUUID();
        fileInfoEntity.setFileId(newFileId);
    }
}
