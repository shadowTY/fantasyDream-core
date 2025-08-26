package com.fantansyDream.core.fantasyDreamcore.service.pipe;

import com.fantansyDream.core.fantasyDreamcore.service.entity.MultipartFileInfoEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service("fileRenameProcessor")
public class FileRenameProcessor implements FileProcessor {

    @Override
    public void process(MultipartFileInfoEntity entity) {
        MultipartFile file = entity.getFile();
        String userId = entity.getUserId();
        String originalFilename = file.getOriginalFilename();
        String newName = userId + "_" + originalFilename + "_" + System.currentTimeMillis();
        entity.getEntity().setFileName(newName);
    }
}
