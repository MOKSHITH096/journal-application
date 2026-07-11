package com.Demo.gernalApp.service;


import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

@SpringBootTest
public class redisTests {

    @Autowired
    private RedisTemplate redisTemplate;

    @Disabled
    @Test
    public void test(){
        redisTemplate.opsForValue().set("email","mokshithreddy0903@gmail.com");
        Object email = redisTemplate.opsForValue().get("email");
    }
}
