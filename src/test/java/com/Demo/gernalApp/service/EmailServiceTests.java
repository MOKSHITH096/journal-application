package com.Demo.gernalApp.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class EmailServiceTests {

    @Autowired
    private EmailServices emailServices;

    @Test
    void sendMailTest() {

        emailServices.sendEmail(
                "mokshithreddy0903@gmail.com",
                "Testing Mail",
                "Hello, this is a test email from my Journal App."
        );
    }
}