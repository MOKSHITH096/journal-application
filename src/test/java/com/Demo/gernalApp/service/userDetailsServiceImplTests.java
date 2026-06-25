package com.Demo.gernalApp.service;

import com.Demo.gernalApp.repository.userRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import com.Demo.gernalApp.entity.User;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;

import static org.mockito.Mockito.*;


public class userDetailsServiceImplTests {

    @InjectMocks
    private userDetailServiceImpl userDetailService;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.initMocks(this);
    }

    @Mock
    private userRepository userRepository;

    @Test
    void loadUserBYUsernameTest(){

        User mockUser = new User();
        mockUser.setUserName("Mokshith");
        mockUser.setPassword("bfwjehbfbwe");
        mockUser.setRoles(new ArrayList<>());

        when(userRepository.findByUserName(ArgumentMatchers.anyString()))
                .thenReturn(mockUser);

        UserDetails user = userDetailService.loadUserByUsername("ram");

        Assertions.assertNotNull(user);
    }
}
