package com.ayush.journel_app.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.ayush.journel_app.entity.JournalEntry;


public interface JournalEntryRepository extends MongoRepository<JournalEntry, String>  {
    
}
