package com.fantansyDream.core.fantasyDreamcore.service.impl;

import com.alibaba.nacos.common.utils.CollectionUtils;
import com.fantansyDream.core.fantasyDreamcore.service.FileHandlerPipeService;
import com.fantansyDream.core.fantasyDreamcore.service.entity.MultipartFileInfoEntity;
import com.fantansyDream.core.fantasyDreamcore.service.pipe.FileIdGenerateProcessor;
import com.fantansyDream.core.fantasyDreamcore.service.pipe.FileProcessor;
import com.fantansyDream.core.fantasyDreamcore.service.pipe.FileRenameProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.LinkedList;

@Service(value = "textFileHandlerPipeService")
public class TextFileHandlerPipeServiceImpl implements FileHandlerPipeService {

    private final LinkedList<FileProcessor> list = new LinkedList<>();

    @Autowired
    private FileRenameProcessor fileRenameProcessor;

    @Autowired
    private FileIdGenerateProcessor fileIdGenerateProcessor;


    @Override
    public LinkedList<FileProcessor> createProcessorList() {
        list.add(fileRenameProcessor);
        list.add(fileIdGenerateProcessor);
        return list;
    }

    @Override
    public void execute(MultipartFileInfoEntity entity) {

        createProcessorList();

        if (CollectionUtils.isNotEmpty(list)) {
            list.forEach(e -> e.process(entity));
        }
    }
}
