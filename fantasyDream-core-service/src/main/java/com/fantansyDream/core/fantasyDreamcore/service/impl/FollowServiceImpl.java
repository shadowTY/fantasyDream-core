package com.fantansyDream.core.fantasyDreamcore.service.impl;

import com.fantansyDream.core.fantasyDreamcore.service.FollowService;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FollowServiceImpl implements FollowService {

    @Autowired
    private RabbitAdmin rabbitAdmin;

    @Autowired
    private RabbitTemplate rabbitTemplate;


    @Override
    public void followAuthor(String fanId, String authorId) {

    }

    @Override
    public void unfollowAuthor(String fanId, String authorId) {

    }
}
