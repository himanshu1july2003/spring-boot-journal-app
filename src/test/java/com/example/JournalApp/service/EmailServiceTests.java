package com.example.JournalApp.service;

import com.example.JournalApp.services.EmailService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EmailServiceTests {
    @Autowired
    private EmailService emailService;

    @Test
    void testSendMail()
    {
        emailService.sendEmail("shajsharma01@gmail.com","","uhuhuhujhjhjhj");
    }

}
