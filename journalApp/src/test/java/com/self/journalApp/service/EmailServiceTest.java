package com.self.journalApp.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EmailServiceTest {

    @Autowired
    private EmailService emailService;


    @Test
    public void sendMail()
    {
        emailService.sendEmail("scam4298@gmail.com","Hello There","This a mail sent from IntelliJIdea...");
    }
}
