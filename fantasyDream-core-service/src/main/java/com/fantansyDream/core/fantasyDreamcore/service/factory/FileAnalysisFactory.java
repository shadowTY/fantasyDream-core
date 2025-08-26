package com.fantansyDream.core.fantasyDreamcore.service.factory;

import com.alibaba.nacos.shaded.com.google.common.collect.ImmutableList;
import com.fantansyDream.core.fantasyDreamcore.service.FileHandlerPipeService;
import com.fantansyDream.core.fantasyDreamcore.service.impl.PictureFileHandlerPipeServiceImpl;
import com.fantansyDream.core.fantasyDreamcore.service.impl.TextFileHandlerPipeServiceImpl;
import com.fantansyDream.core.fantasyDreamcore.service.impl.VideoFileHandlerPipeServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
public class FileAnalysisFactory {

    public static final List<String> TEXT_TYPE_LIST = ImmutableList.of("txt");

    public static final List<String> PICTURE_TYPE_LIST = ImmutableList.of("jpeg", "png");

    public static final List<String> VIDEO_TYPE_LIST = ImmutableList.of("mp4","avi");

    @Autowired
    @Qualifier("textFileHandlerPipeService")
    private FileHandlerPipeService textFileHandlerPipeService;

    @Autowired
    @Qualifier("pictureFileHandlerPipeService")
    private FileHandlerPipeService pictureFileHandlerPipeService;

    @Autowired
    @Qualifier("videoFileHandlerPipeService")
    private FileHandlerPipeService videoFileHandlerPipeService;

    public FileHandlerPipeService createPipeService(String fileType) {
        if (TEXT_TYPE_LIST.contains(fileType)) {
            return textFileHandlerPipeService;
        } else if (PICTURE_TYPE_LIST.contains(fileType)) {
            return pictureFileHandlerPipeService;
        } else if (VIDEO_TYPE_LIST.contains(fileType)) {
            return videoFileHandlerPipeService;
        } else {
            log.info("c.f.c.f.s.f.AbstractFileAnalysisFactory.createPipeService fail, fileType is {}", fileType);
            throw new RuntimeException("暂不支持该种文件类型的上传");
        }
    }
}
