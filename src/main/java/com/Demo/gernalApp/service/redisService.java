package com.Demo.gernalApp.service;

import com.Demo.gernalApp.apiResponse.weatherResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;

@Service
@Slf4j
public class redisService {

    @Autowired
    private RedisTemplate redisTemplate;

    public <T> T get(String key, Class<T> entityClass){
        try {
            Object o = redisTemplate.opsForValue().get(key);
            ObjectMapper objectMapper = new ObjectMapper();

            return objectMapper.readValue(o.toString(), entityClass);
        } catch (Exception e) {
            log.error("Error with Redis" + e);
            return null;
        }
    }

    public void set(String key, Object obj, Long ttl) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();

            String jsonValue = objectMapper.writeValueAsString(obj);

            redisTemplate.opsForValue().set(
                    key,
                    jsonValue,
                    ttl,
                    TimeUnit.SECONDS
            );

        } catch (Exception e) {
            log.error("Error with Redis", e);
        }
    }
}
