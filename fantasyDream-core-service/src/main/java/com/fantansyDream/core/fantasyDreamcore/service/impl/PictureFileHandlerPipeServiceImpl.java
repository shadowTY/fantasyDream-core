package com.fantansyDream.core.fantasyDreamcore.service.impl;

import com.alibaba.nacos.common.utils.CollectionUtils;
import com.fantansyDream.core.fantasyDreamcore.service.FileHandlerPipeService;
import com.fantansyDream.core.fantasyDreamcore.service.entity.MultipartFileInfoEntity;
import com.fantansyDream.core.fantasyDreamcore.service.pipe.FileIdGenerateProcessor;
import com.fantansyDream.core.fantasyDreamcore.service.pipe.FileProcessor;
import com.fantansyDream.core.fantasyDreamcore.service.pipe.FileRenameProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.LinkedList;

@Service(value = "pictureFileHandlerPipeService")
public class PictureFileHandlerPipeServiceImpl implements FileHandlerPipeService {

    @Autowired
    @Qualifier("fileRenameProcessor")
    private  FileRenameProcessor fileRenameProcessor;

    @Autowired
    @Qualifier("fileIdGenerateProcessor")
    private  FileIdGenerateProcessor fileIdGenerateProcessor;

    @Override
    public LinkedList<FileProcessor> createProcessorList() {
        LinkedList<FileProcessor> fileProcessors = new LinkedList<>();
        fileProcessors.add(fileRenameProcessor);
        fileProcessors.add(fileIdGenerateProcessor);
        return fileProcessors;
    }

    @Override
    public void execute(MultipartFileInfoEntity entity) {
        LinkedList<FileProcessor> processorList = createProcessorList();
        if (CollectionUtils.isNotEmpty(processorList)) {
            processorList.forEach(e -> e.process(entity));
        }
    }
}
