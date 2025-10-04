package com.self.journalApp.service;

import com.self.journalApp.entity.JournalEntry;
import com.self.journalApp.entity.UserEntity;
import com.self.journalApp.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class JournalEntryService {



    @Autowired
    private JournalEntryRepository journalEntryRepository;

    @Autowired
    private UserService userService;

    private static final Logger logger= LoggerFactory.getLogger(JournalEntryService.class);

    @Transactional
    public void saveEntry(JournalEntry journalEntry, String username)  // POST
    {
        try{
            UserEntity userEntity=userService.findByUsername(username);
            journalEntry.setDate(LocalDateTime.now());
            JournalEntry saved=journalEntryRepository.save(journalEntry);
            userEntity.getJournalEntries().add(saved);
            userService.saveNewUser(userEntity);

        }
        catch(Exception e)
        {
            logger.info("Error occurred");
            throw new RuntimeException("An error has occureeed while saving the entry");
        }

    }

    public List<JournalEntry> getAll() // GET
    {
        return journalEntryRepository.findAll();
    }

    public Optional<JournalEntry> getEntryById(ObjectId Id)
    {
        return journalEntryRepository.findById(Id);
    }

    @Transactional
    public void deleteById(ObjectId Id, String username)
    {try{
        UserEntity user=userService.findByUsername(username);
        boolean b=user.getJournalEntries().removeIf(x -> x.getId().equals(Id));
        if(b)
        {
            userService.saveUser(user);
            journalEntryRepository.deleteById(Id);
        }}
    catch(Exception e)
    {
        System.out.println(e);
        throw  new RuntimeException("An error has been encountered");
    }
    }




}


//controller --> service --> repo