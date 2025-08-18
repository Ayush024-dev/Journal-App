package com.ayush.journel_app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ayush.journel_app.entity.JournalEntry;
import com.ayush.journel_app.services.JournelEntryService;

@RestController
@RequestMapping("/journal")
public class JournelEntryController {
    
    @Autowired 
    private JournelEntryService journelEntryService;

    @GetMapping
    public List<JournalEntry> getAll(){
        return null;
    }

    @PostMapping
    public boolean createEntry(@RequestBody JournalEntry myEntry){
        journelEntryService.saveEntry(myEntry);
        return true;
    }
}
