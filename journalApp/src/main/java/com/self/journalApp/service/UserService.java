package com.self.journalApp.service;

import com.self.journalApp.entity.UserEntity;
import com.self.journalApp.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class UserService {



    @Autowired
    private UserRepository userRepository;

    private static final PasswordEncoder passwordEncoder= new BCryptPasswordEncoder();

    //private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    public void saveNewUser(UserEntity userEntity)  // POST
    {
        try {
            userEntity.setPassword(passwordEncoder.encode(userEntity.getPassword()));
            userEntity.setRoles(Arrays.asList("USER"));
            userRepository.save(userEntity);
        }
        catch (Exception e)
        {
            log.error("Error Saving New User For {}",userEntity.getUsername());
        }
    }


    public void saveAdmin(UserEntity userEntity)  // POST
    {
        userEntity.setPassword(passwordEncoder.encode(userEntity.getPassword()));
        userEntity.setRoles(Arrays.asList("USER","ADMIN"));
        userRepository.save(userEntity);
    }

    public void saveUser(UserEntity userEntity)  // POST
    {

        userRepository.save(userEntity);
    }

    public List<UserEntity> getAll() // GET
    {
        return userRepository.findAll();
    }

    public Optional<UserEntity> getEntryById(ObjectId Id)
    {
        return userRepository.findById(Id);
    }

    public void deleteByUsername(String username)
    {
        userRepository.deleteByUsername(username);
    }

    public UserEntity findByUsername(String username)
    {
        return userRepository.findByUsername(username);
    }

}


//controller --> service --> repo