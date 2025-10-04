package com.self.journalApp.controller;


import com.self.journalApp.entity.UserEntity;
import com.self.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;

    @GetMapping("/all-users")
    public ResponseEntity<List<UserEntity>> getAllUsers()
    {
       List<UserEntity> all =userService.getAll();
        if(all != null && !all.isEmpty())
        {
            return new ResponseEntity<>(all, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PostMapping("/add-admin")
    public void createAdmin(@RequestBody UserEntity userEntity)
    {
        userService.saveAdmin(userEntity);
    }
}
