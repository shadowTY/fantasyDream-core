package com.fantansyDream.core.fantasyDreamcore.service.feign.fallback;

import com.fantansyDream.core.fantasyDreamcore.entity.FileInfoEntity;
import com.fantansyDream.core.fantasyDreamcore.service.feign.FileCoreFeignService;
import com.fantansyDream.core.fantasyDreamcore.service.request.FileInfoRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

@Component
public class FileCoreServiceFallback implements FileCoreFeignService {
    @Override
    public String test() {
        return "fail";
    }

    @Override
    public String uploadFile(File file) {
        return "";
    }

    @Override
    public FileInfoEntity selectById(FileInfoRequest request) {
        throw new RuntimeException("fail");
    }

    @Override
    public String uploadMultipartFile(MultipartFile file) {
        throw new RuntimeException("fail");
    }
}
