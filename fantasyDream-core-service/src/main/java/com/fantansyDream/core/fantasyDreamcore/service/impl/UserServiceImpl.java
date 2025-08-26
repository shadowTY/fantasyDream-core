package com.fantansyDream.core.fantasyDreamcore.service.impl;

import com.fantansyDream.core.fantasyDreamcore.service.UserService;
import com.fantansyDream.core.fantasyDreamcore.service.entity.FansUserInfoEntity;
import com.fantansyDream.core.fantasyDreamcore.service.entity.UserInfoEntity;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {


    @Override
    public List<String> listSubscriber(String userId) {
        // todo 逻辑实现
        return Arrays.asList("111", "222");
    }

    @Override
    public UserInfoEntity selectByUserId(String userId) {
        // todo 逻辑实现
        UserInfoEntity mockUser = new UserInfoEntity();
        mockUser.setUserId(userId);
        mockUser.setUserName("root");

        FansUserInfoEntity fansUserInfoEntity = new FansUserInfoEntity();
        fansUserInfoEntity.setUserId("111");

        FansUserInfoEntity fansUserInfoEntity2 = new FansUserInfoEntity();
        fansUserInfoEntity2.setUserId("222");
        mockUser.setFansUserInfoEntities(Arrays.asList(fansUserInfoEntity, fansUserInfoEntity2));
        mockUser.setSubscriberUsers(Arrays.asList("111", "222"));
        return mockUser;
    }

    @Override
    public UserInfoEntity getUserInfoFromSession() {
        // todo 逻辑实现
        UserInfoEntity mockUser = new UserInfoEntity();
        mockUser.setUserId("222");
        mockUser.setUserName("222");
        mockUser.setSubscriberUsers(Collections.singletonList("root"));
        return mockUser;
    }
}
