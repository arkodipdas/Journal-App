package com.self.journalApp.repository;

import com.self.journalApp.entity.UserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import java.util.List;

public class  UserRepoImpl {

    @Autowired
    private MongoTemplate mongoTemplate;

    public List<UserEntity> getUserForSA(){
        Query query=new Query();
        query.addCriteria(Criteria.where("email").exists(true));
        query.addCriteria(Criteria.where("email").ne(null).ne(""));
        query.addCriteria(Criteria.where("sentimentAnalysis").is(true));
        List<UserEntity> users=mongoTemplate.find(query,UserEntity.class);
        return users;
    }

}
