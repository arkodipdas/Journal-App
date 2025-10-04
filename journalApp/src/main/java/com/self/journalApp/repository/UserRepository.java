package com.self.journalApp.repository;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.self.journalApp.entity.UserEntity;


public interface UserRepository extends MongoRepository<UserEntity, ObjectId> {

    UserEntity findByUsername(String userName);

    void deleteByUsername(String username);

}
