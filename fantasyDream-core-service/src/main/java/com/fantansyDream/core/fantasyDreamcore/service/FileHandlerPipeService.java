package com.fantansyDream.core.fantasyDreamcore.service;

import com.fantansyDream.core.fantasyDreamcore.service.entity.MultipartFileInfoEntity;
import com.fantansyDream.core.fantasyDreamcore.service.pipe.FileProcessor;

import java.util.LinkedList;

public interface FileHandlerPipeService {

    /**
     *  创建处理器链条
     * @return
     */
    LinkedList<FileProcessor> createProcessorList();


    /**
     *  执行处理器操作
     */
    void execute(MultipartFileInfoEntity entity);


}
