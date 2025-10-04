package com.self.journalApp.service;

import com.self.journalApp.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class UserServiceTests {

    @Autowired
    private UserRepository userRepository;

    @Test
    public void testFindByUsername(){
        assertNotNull(userRepository.findByUsername("arko"));

    }

    @ParameterizedTest
    @CsvSource({"1,2,3",
                "3,3,6"
    })
    public void test(int a,int b,int expected){
        assertEquals(expected,a+b);
    }

}
