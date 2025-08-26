package com.fantansyDream.core.fantasyDreamcore.service.rabbitMq;

public interface DynamicQueueService {

    void createAndListenQueue(String userId);
}
