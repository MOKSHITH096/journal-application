package com.Demo.gernalApp.service;

import com.Demo.gernalApp.repository.userRepository;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class userServiceTest {

    @Autowired
    private userRepository userRepository;

    @Disabled
    @Test
    public void testAdd(){
        assertNotNull(userRepository.findByUserName("Mokshith"));
    }

    @ParameterizedTest
    @CsvSource({
            "1,2,3",
            "1,2,4"
    })
    public void testPara(int a,int b,int expected){
        assertEquals(expected,a+b,"failed for:" + a + b);
    }
}
