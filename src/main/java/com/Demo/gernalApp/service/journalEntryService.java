package com.Demo.gernalApp.service;

import com.Demo.gernalApp.entity.User;
import com.Demo.gernalApp.entity.journalEntry;
import com.Demo.gernalApp.repository.journalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;


@Component
public class journalEntryService {

    @Autowired
    private journalEntryRepository journalEntryRepository;
    @Autowired
    private userService userService;


    @Transactional
    public void saveEntry(journalEntry journalEntry, String userName){
        try {
            User user = userService.findByUserName(userName);
            if(user == null){
                throw new RuntimeException("User not found: " + userName);
            }
            journalEntry saved = journalEntryRepository.save(journalEntry);
            user.getJournalEntries().add(saved);
            userService.saveNewUser(user);
        } catch (Exception e) {
            throw new RuntimeException("Error Occurred while Saving the entry",e);
        }
    }

    public void saveEntry(journalEntry journalEntry){
        journalEntryRepository.save(journalEntry);
    }

    public List<journalEntry> getAll(){
        return journalEntryRepository.findAll();
    }

    public Optional<journalEntry> getEntryById(ObjectId Id){
        return journalEntryRepository.findById(Id);
    }

    @Transactional
    public boolean deleteEntryById(ObjectId id,String userName){
        boolean removed = false;
        try {
            User user = userService.findByUserName(userName);
            removed = user.getJournalEntries().removeIf(x -> x.getId().equals(id));
            if(removed){
                userService.saveNewUser(user);
                journalEntryRepository.deleteById(id);
            }
        } catch (Exception e) {
            System.out.println(e);
            throw new RuntimeException("An Error occured while delecting the record" + e);
        }
        return removed;
    }
}
