package com.ayush.journel_app.services;

import org.springframework.beans.factory.annotation.Autowired;
import com.ayush.journel_app.repository.JournalEntryRepository;

public class JournelEntryService {
    
    @Autowired
    private JournalEntryRepository journalEntryRepository;

}
