package com.self.journalApp.controller;

import com.self.journalApp.entity.JournalEntry;
import com.self.journalApp.entity.UserEntity;
import com.self.journalApp.service.JournalEntryService;
import com.self.journalApp.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/journal")
public class JournalEntryController2 {


    @Autowired
    private JournalEntryService journalEntryService;

    @Autowired
    private UserService userService;



    @GetMapping("/entries")      // Finding journals by specific users
    public ResponseEntity<?> getAllJournalEntriesOfUser(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String userName = auth.getName();

        UserEntity user=userService.findByUsername(userName);
       List<JournalEntry> all=user.getJournalEntries();
       if(all!=null)
       {
           return new ResponseEntity<>(HttpStatus.OK);
       }
       return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/find/{myId}")
    public ResponseEntity<JournalEntry> getEntrybyId(@PathVariable ObjectId myId)
    {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String userName = auth.getName();
        UserEntity user = userService.findByUsername(userName);
        List<JournalEntry>collect=user.getJournalEntries().stream().filter(x -> x.getId().equals(myId)).collect(Collectors.toList());
        if(!collect.isEmpty())
        {
            Optional<JournalEntry> journalEntry=journalEntryService.getEntryById(myId);
            if(journalEntry.isPresent()){
                return new ResponseEntity<>(journalEntry.get(), HttpStatus.OK);
            }

        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/create")                      //DONE
    public ResponseEntity<JournalEntry> createEntry(@RequestBody JournalEntry myEntry)
    {
        Authentication auth=SecurityContextHolder.getContext().getAuthentication();
        String userName= auth.getName();
        try {
            journalEntryService.saveEntry(myEntry,userName);
            return new ResponseEntity<>(myEntry, HttpStatus.OK);
        }
        catch(Exception e)
        {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        }


    @DeleteMapping("/delete/{myId}")
    public void deleteEntry(@PathVariable ObjectId myId)
    {
        Authentication auth=SecurityContextHolder.getContext().getAuthentication();
        String userName= auth.getName();
        journalEntryService.deleteById(myId,userName);
    }

    @PutMapping("/update/{myId}")
    public ResponseEntity<JournalEntry> updateEntrybyId(@PathVariable ObjectId myId,@RequestBody JournalEntry myEntry)
    {
        Authentication auth=SecurityContextHolder.getContext().getAuthentication();
        String userName= auth.getName();

        UserEntity user = userService.findByUsername(userName);
        List<JournalEntry>collect=user.getJournalEntries().stream().filter(x -> x.getId().equals(myId)).collect(Collectors.toList());

        if(!collect.isEmpty())
        {
            Optional<JournalEntry> journalEntry=journalEntryService.getEntryById(myId);
            if(journalEntry.isPresent()){
                JournalEntry old=journalEntry.get();
                old.setContent(myEntry.getContent()!=null? myEntry.getContent() : old.getContent());
                old.setTitle(myEntry.getTitle()!=null?myEntry.getTitle(): old.getTitle());
                journalEntryService.saveEntry(old,userName);
                return new ResponseEntity<>(myEntry,HttpStatus.OK);

            }

        }


        JournalEntry old=journalEntryService.getEntryById(myId).orElse(null);
        if(old!=null)
        {

        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}

