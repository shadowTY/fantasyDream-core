package com.fantansyDream.core.fantasyDreamcore.service.rabbitMq;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.listener.SimpleMessageListenerContainer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

@Service
public class DynamicQueueServiceImpl implements DynamicQueueService {

    @Autowired
    private AmqpAdmin amqpAdmin; // 队列/交换机/绑定管理

    @Autowired
    private SimpleMessageListenerContainer messageListenerContainer; // 监听容器

    @Autowired
    private TopicExchange dynamicTopicExchange;

    @Autowired
    private DynamicQueueListener dynamicQueueListener;

    @Override
    public void createAndListenQueue(String userId) {
        // 1. 生成唯一队列名（避免冲突）
        String queueName = "queue.user." + userId;

        // 2. 检查队列是否已存在
        if (!isQueueExists(queueName)) {
            // 3. 创建队列
            Map<String, Object> arguments = new HashMap<>();
            arguments.put("x-dead-letter-exchange", "dlx-exchange"); // 死信交换机
            arguments.put("x-dead-letter-routing-key", "dlx-routing-key"); // 死信路由键
            arguments.put("x-message-ttl", 60*2*1000); // 2分钟TTL（单位：毫秒）
            Queue queue = QueueBuilder.durable(queueName)
                    .withArguments(arguments)
                    .build();
            amqpAdmin.declareQueue(queue);

            // 4. 绑定到主题交换机（路由键：user.{userId}）
            Binding binding = BindingBuilder.bind(queue)
                    .to(dynamicTopicExchange)
                    .with("user." + userId);
            amqpAdmin.declareBinding(binding);

            System.out.println("✅ 动态创建队列：" + queueName);
        }

        // 5. 动态添加队列到监听容器
        messageListenerContainer.addQueueNames(queueName);
        messageListenerContainer.setMessageListener(dynamicQueueListener);
        // 启动监听
        messageListenerContainer.start();
    }

    /**
     * 检查队列是否存在
     * @param queueName 队列名
     * @return true-存在
     */
    private boolean isQueueExists(String queueName) {
        Properties queueProps = amqpAdmin.getQueueProperties(queueName);
        return queueProps != null;
    }
}
