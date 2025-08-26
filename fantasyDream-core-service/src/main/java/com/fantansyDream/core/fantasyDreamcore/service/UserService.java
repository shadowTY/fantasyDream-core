package com.fantansyDream.core.fantasyDreamcore.service;

import com.fantansyDream.core.fantasyDreamcore.service.entity.UserInfoEntity;

import java.util.List;

public interface UserService {

    /**
     *  获取订阅了该用户的用户列表
     * @param userId
     * @return
     */
    List<String> listSubscriber(String userId);

    /**
     *  根据用户id查询用户信息
     * @param userId
     * @return
     */
    UserInfoEntity selectByUserId(String userId);

    /**
     *  从session中获取用户信息
     * @return
     */
    UserInfoEntity getUserInfoFromSession();


}
