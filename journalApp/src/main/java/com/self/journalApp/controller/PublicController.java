package com.self.journalApp.controller;


import com.self.journalApp.entity.UserEntity;
import com.self.journalApp.service.UserDetailsServiceImpl;
import com.self.journalApp.service.UserService;
import com.self.journalApp.utils.JWTUtil;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequestMapping("/public")    // unauthenticated
public class PublicController {

    //private static final Logger log = LoggerFactory.getLogger(PublicController.class);
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserDetailsServiceImpl userDetailsService;

    @Autowired
    private UserService userService;

    @Autowired
    private JWTUtil jwtUtil;

    @PostMapping("/add-users")
    public void createUser(@RequestBody UserEntity userEntity)
    {
        userService.saveNewUser(userEntity);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserEntity userEntity)
    {
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(userEntity.getUsername(), userEntity.getPassword()));
            UserDetails userDetails=userDetailsService.loadUserByUsername(userEntity.getUsername());
            String jwt=jwtUtil.generateToken(userDetails.getUsername());
            return new ResponseEntity<>(jwt, HttpStatus.OK);
        }
        catch (Exception e)
        {
            log.error("Error Logging In");
            return new ResponseEntity<>("Incorrect Username or Password",HttpStatus.NOT_FOUND);
        }

        }


}
