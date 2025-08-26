package com.fantansyDream.core.fantasyDreamcore.service.feign;


import com.fantansyDream.core.fantasyDreamcore.entity.FileInfoEntity;
import com.fantansyDream.core.fantasyDreamcore.service.feign.fallback.FileCoreServiceFallback;
import com.fantansyDream.core.fantasyDreamcore.service.request.FileInfoRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

@FeignClient(value = "fantasyDream-core",
        contextId = "FileCoreFeignService",
        fallback = FileCoreServiceFallback.class)
public interface FileCoreFeignService {

    @RequestMapping("/test")
    String test();

    @PostMapping("/uploadFile")
    String uploadFile (@RequestBody File file);

    @PostMapping("/selectById")
    FileInfoEntity selectById(@RequestBody FileInfoRequest request);

    @PostMapping(value = "/uploadMultipartFile", consumes = "multipart/form-data")
    String uploadMultipartFile(@RequestPart("file") MultipartFile file);



}
