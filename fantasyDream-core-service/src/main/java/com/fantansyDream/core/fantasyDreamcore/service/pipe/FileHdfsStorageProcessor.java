package com.fantansyDream.core.fantasyDreamcore.service.pipe;

import com.fantansyDream.core.fantasyDreamcore.service.entity.MultipartFileInfoEntity;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service(value = "fileHdfsStorageProcessor")
public class FileHdfsStorageProcessor implements FileProcessor{

    @Override
    public void process(MultipartFileInfoEntity entity) {
        // todo 将文件存储至hdfs
        log.info("c.f.c.f.s.p.FileHdfsStorageProcessor.Process store success");
    }
}
