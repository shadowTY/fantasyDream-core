package com.fantansyDream.core.fantasyDreamcore.web;

import com.alibaba.fastjson2.JSON;
import com.fantansyDream.core.fantasyDreamcore.entity.FileInfoEntity;
import com.fantansyDream.core.fantasyDreamcore.service.FileCoreService;
import com.fantansyDream.core.fantasyDreamcore.service.request.FileInfoRequest;
import com.fantansyDream.core.fantasyDreamcore.service.response.FileInfoVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
@Slf4j
public class TestController {

    @Autowired
    private FileCoreService fileCoreService;

    @RequestMapping("/test")
    @ResponseBody
    public String test11() {
        log.info("test----- 进入到controller方法");
        String s = "test fantasyDrem-core-web";
        return s;
    }

    @RequestMapping("/hello")
    @ResponseBody
    public String test() {
        return "success";
    }

    @RequestMapping("/selectById")
    @ResponseBody
    public FileInfoVO selectById(@RequestBody FileInfoRequest request) {
        log.info("test---- request is {}", JSON.toJSONString(request));
        if (Objects.isNull(request)) {
            return new FileInfoVO();
        }
        FileInfoEntity entity = fileCoreService.selectById(request.getId());
        return FileInfoVO.convertFromFileInfoEntity(entity);

    }


}
