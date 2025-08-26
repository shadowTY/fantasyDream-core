package com.fantansyDream.core.fantasyDreamcore.service.entity;

import lombok.Data;

@Data
public class FansUserInfoEntity {
    /**
     *  当前用户id
     */
    private String userId;

    /**
     *  当前用户名称
     */
    private String userName;

    /**
     *  关注的用户id
     */
    private String subscriberUserId;

    /**
     *  当前用户的粉丝等级
     */
    private String fansLevel;


}
