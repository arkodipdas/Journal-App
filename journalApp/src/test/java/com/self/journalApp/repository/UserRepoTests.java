package com.self.journalApp.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertTrue;



@SpringBootTest
public class UserRepoTests {

    @Autowired
    private UserRepoImpl userRepo;

    @Test
    public void testUserRepo(){

        userRepo.getUserForSA();

    }
}
