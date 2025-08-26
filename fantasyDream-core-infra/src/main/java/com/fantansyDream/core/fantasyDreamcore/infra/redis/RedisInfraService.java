package com.fantansyDream.core.fantasyDreamcore.infra.redis;


public interface RedisInfraService {

    void set(String key, Object value);

    void setWithExpire(String key, Object value, long expire);

    Object get(String key);

    void delete(String key);

    boolean expire(String key, long expire);


}
