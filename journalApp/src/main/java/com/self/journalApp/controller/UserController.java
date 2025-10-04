package com.self.journalApp.controller;

import com.self.journalApp.apiResponse.WeatherResponse;
import com.self.journalApp.entity.UserEntity;
import com.self.journalApp.repository.UserRepository;
import com.self.journalApp.service.UserService;
import com.self.journalApp.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WeatherService weatherService;

    @GetMapping
    public List<UserEntity> getAll()
    {
        return userService.getAll();
    }

    @GetMapping("/weather")
    public ResponseEntity<?> getWeather(){
        Authentication auth=SecurityContextHolder.getContext().getAuthentication();
        WeatherResponse weatherResponse=weatherService.report("Hyderabad");
        String greeting="";
        if(weatherResponse != null)
        {
            greeting=" Weather feels like " + weatherResponse.getCurrent().getFeelsLike();
        }
        return new ResponseEntity<>("Hi " + auth.getName() + greeting,HttpStatus.OK );

    }

    @PutMapping("/update")            //authentication required
    public ResponseEntity<?> updateUser(@RequestBody UserEntity userEntity)
    {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            String userName = auth.getName();
            UserEntity userInDb = userService.findByUsername(userName);
            userInDb.setUsername(userEntity.getUsername());
            userInDb.setPassword(userEntity.getPassword());
            userService.saveNewUser(userInDb);
            return new ResponseEntity<>(HttpStatus.OK);
        }
        catch (Exception e){
        return  new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }
    }

    @DeleteMapping("/delete-user")          //authentication required
    public boolean deleteUser(@RequestBody UserEntity userEntity)
    {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        userRepository.deleteByUsername(auth.getName());
        return true;

    }


}

