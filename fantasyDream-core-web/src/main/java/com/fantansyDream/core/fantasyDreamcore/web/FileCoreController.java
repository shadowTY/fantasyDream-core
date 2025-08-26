package com.fantansyDream.core.fantasyDreamcore.web;

import com.alibaba.fastjson2.JSON;
import com.fantansyDream.core.fantasyDreamcore.service.FileCoreService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@RestController
public class FileCoreController {

    @Autowired
    public FileCoreService fileCoreService;

    @PostMapping("/uploadMultipartFile")
    @ResponseBody
    public String uploadMultipartFile(@RequestPart("file") MultipartFile file, @RequestParam String userId) {
        String fileId = fileCoreService.uploadMultipartFile(file, userId);
        log.info("c.f.c.f.w.FileCoreController fileId is {}", fileId);
        return fileId;
    }
}
