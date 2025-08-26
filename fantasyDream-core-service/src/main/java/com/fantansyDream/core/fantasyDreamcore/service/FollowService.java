package com.fantansyDream.core.fantasyDreamcore.service;

public interface FollowService {

    void followAuthor(String fanId, String authorId);

    void unfollowAuthor(String fanId, String authorId);
}
