package com.fantansyDream.core.fantasyDreamcore.service.Thread;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.ThreadPoolExecutor;

@Configuration
public class ThreadPoolConfig {

    @Bean("asyncThreadPool")
    public ThreadPoolTaskExecutor threadPoolTaskExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        // 1. 核心线程数：即使空闲也保留的线程数
        executor.setCorePoolSize(5);
        // 2. 最大线程数：核心线程 + 临时线程的总上限
        executor.setMaxPoolSize(10);
        // 3. 队列容量：任务队列最大长度（任务先入队列，队列满再创建临时线程）
        executor.setQueueCapacity(100);
        // 4. 临时线程空闲存活时间（单位：秒）
        executor.setKeepAliveSeconds(60);
        // 5. 拒绝策略：当队列和线程都满时，如何处理新任务
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        // 6. 线程名前缀（方便日志追踪）
        executor.setThreadNamePrefix("Async-");

        executor.initialize();
        return executor;
    }
}
