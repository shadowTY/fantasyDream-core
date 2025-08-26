package com.fantansyDream.core.fantasyDreamcore.service.rabbitMq;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.CachingConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.rabbit.listener.SimpleMessageListenerContainer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {


    @Bean
    public CachingConnectionFactory connectionFactory() {
        CachingConnectionFactory connectionFactory = new CachingConnectionFactory();
        connectionFactory.setHost("localhost");   // MQ 主机
        connectionFactory.setPort(5672);          // 端口
        connectionFactory.setUsername("guest");   // 账号
        connectionFactory.setPassword("guest");   // 密码
        connectionFactory.setVirtualHost("/");
        return connectionFactory;
    }

    @Bean
    public RabbitAdmin rabbitAdmin(CachingConnectionFactory connectionFactory) {
        // 配置 RabbitMQ 连接参数（根据实际环境修改）
        return new RabbitAdmin(connectionFactory);
    }

    // 声明主题交换机（所有动态队列绑定到该交换机）
    @Bean("dynamicTopicExchange")
    public TopicExchange dynamicTopicExchange() {
        return new TopicExchange("dynamic.topic", true, false);
    }

    // 声明 SimpleMessageListenerContainer（用于动态添加监听）
    @Bean
    public SimpleMessageListenerContainer messageListenerContainer(CachingConnectionFactory connectionFactory) {
        SimpleMessageListenerContainer container = new SimpleMessageListenerContainer(connectionFactory);
        // 关键：设置手动确认模式（MANUAL）
        container.setAcknowledgeMode(AcknowledgeMode.MANUAL);
        container.setExposeListenerChannel(true);
        container.setAutoStartup(true);
        return container;
    }


    @Bean
    public DirectExchange dlxExchange() {
        return new DirectExchange("dlx-exchange"); // 死信交换机
    }

    @Bean
    public Queue dlxQueue() {
        return new Queue("dlx-queue"); // 死信队列
    }

    @Bean
    public Binding dlxBinding() {
        return BindingBuilder.bind(dlxQueue())
                .to(dlxExchange())
                .with("dlx-routing-key"); // 绑定死信交换机与队列
    }


}
