package com.fantansyDream.core.fantasyDreamcore;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
@EnableAsync
@MapperScan("com.fantansyDream.core.fantasyDreamcore.mapper")
public class FantasyDreamCoreApplication {

    public static void main(String[] args) {
        SpringApplication.run(FantasyDreamCoreApplication.class, args);
    }

}
