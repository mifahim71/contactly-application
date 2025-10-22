package com.akatsuki.contactly.serviceTests;

import com.akatsuki.contactly.impl.EmailServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EmailServiceTests {

    @Autowired
    private EmailServiceImpl emailService;

    @Test
    void sendEmail(){
        emailService.sendEmail("lifehacker.bd.71@gmail.com","tesing emails","Hey this sending email from contactly");
    }
}
