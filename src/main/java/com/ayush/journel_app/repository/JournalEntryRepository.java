package com.ayush.journel_app.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.ayush.journel_app.entity.JournalEntry;
import java.util.List;

public interface JournalEntryRepository extends MongoRepository<JournalEntry, String>  {
    List<JournalEntry> findByTitle(String title);
    List<JournalEntry> findByContent(String content);
    List<JournalEntry> findByTitleAndContent(String title, String content);
    List<JournalEntry> findByTitleOrContent(String title, String content);
    List<JournalEntry> findByTitleContaining(String title);
    List<JournalEntry> findByContentContaining(String content);
}
