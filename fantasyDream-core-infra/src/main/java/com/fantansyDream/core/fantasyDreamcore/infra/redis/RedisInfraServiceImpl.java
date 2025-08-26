package com.fantansyDream.core.fantasyDreamcore.infra.redis;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class RedisInfraServiceImpl implements RedisInfraService{

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;  // 注入自定义RedisTemplate

    // ========== String类型操作 ==========
    /** 存储字符串（无过期时间） */
    @Override
    public void set(String key, Object value) {
        redisTemplate.opsForValue().set(key, value);
    }

    /** 存储字符串（带过期时间，单位：秒） */
    @Override
    public void setWithExpire(String key, Object value, long expire) {
        redisTemplate.opsForValue().set(key, value, expire, TimeUnit.SECONDS);
    }

    /** 查询字符串 */
    @Override
    public Object get(String key) {
        return redisTemplate.opsForValue().get(key);
    }

    /** 删除key */
    @Override
    public void delete(String key) {
        redisTemplate.delete(key);
    }

    /** 设置过期时间（对已有key生效） */
    @Override
    public boolean expire(String key, long expire) {
        return redisTemplate.expire(key, expire, TimeUnit.SECONDS);
    }
}
