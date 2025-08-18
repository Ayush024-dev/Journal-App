package com.ayush.journel_app.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ayush.journel_app.entity.JournalEntry;
import com.ayush.journel_app.repository.JournalEntryRepository;

@Service
public class JournelEntryService {
    
    @Autowired
    private JournalEntryRepository journalEntryRepository;

    public void saveEntry(JournalEntry journalEntry){
        journalEntryRepository.save(journalEntry);
    }

}
