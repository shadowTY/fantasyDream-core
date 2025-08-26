package com.fantansyDream.core.fantasyDreamcore.service.entity;

import lombok.Data;

import java.util.List;

@Data
public class UserInfoEntity {

    /**
     *  用户id
     */
    private String userId;

    /**
     *  用户名
     */
    private String userName;

    /**
     *
     *  该用户被其他用户订阅的 其他用户列表
     */
    private List<FansUserInfoEntity> fansUserInfoEntities;

    /**
     *  被该用户订阅的用户id列表
     */
    private List<String> subscriberUsers;

    /**
     *  新文件上传交换机
     */
    private String newProductUploadExchange;
}
