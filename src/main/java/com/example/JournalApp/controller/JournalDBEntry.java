package com.example.JournalApp.controller;

import com.example.JournalApp.entity.JavaEntry;
import com.example.JournalApp.entity.User;
import com.example.JournalApp.services.JournalService;
import com.example.JournalApp.services.UserServive;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/journal")
public class JournalDBEntry {

    @Autowired
    private JournalService service;
    @Autowired
    private UserServive uservice;
    // ✅ GET all entries
    @GetMapping
    public ResponseEntity<?> getAllentriesOfUser()  {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
       User user=uservice.findByUserName((username));
        List<JavaEntry> all=user.getEntry();
        if(all!=null && !all.isEmpty())
        {
            return new ResponseEntity<>(all,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }
    // ✅ POST new entry
    @PostMapping()
    public ResponseEntity<JavaEntry> createEntry(@RequestBody JavaEntry entry) {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            String username = auth.getName();

            service.saveEntry(entry,username );
            return new ResponseEntity<>(entry,HttpStatus.CREATED);
        }catch (Exception e)
        {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

    }

    // ✅ GET by ID
    @GetMapping("/id/{myId}")
    public ResponseEntity<JavaEntry> getById(@PathVariable ObjectId myId) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        User user=uservice.findByUserName(username);
        List<JavaEntry> collect=user.getEntry().stream().filter(x-> x.getId().equals(myId)).collect(Collectors.toList());
        if(!collect.isEmpty())
        {
            Optional<JavaEntry> entry= service.findId(myId);
            if(entry.isPresent()) {
                return new ResponseEntity<>(entry.get(), HttpStatus.OK);
            }
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    // ✅ DELETE by ID
    @DeleteMapping("/{myId}")
    public ResponseEntity<?> deleteById(@PathVariable ObjectId myId) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
         service.deleteById(myId, username);
         return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    // ✅ UPDATE by ID
    @PutMapping("/{myId}")
    public ResponseEntity<?> updateById(
                                        @PathVariable ObjectId myId,
                                        @RequestBody JavaEntry entry) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        User user=uservice.findByUserName(username);
        List<JavaEntry> collect=user.getEntry().stream().filter(x-> x.getId().equals(myId)).collect(Collectors.toList());
        if(!collect.isEmpty())
        {
            Optional<JavaEntry> entryy= service.findId(myId);
            if(entryy.isPresent()) {
                JavaEntry old = service.findId(myId).orElse(null);

                old.setTitle(entry.getTitle() != null && !entry.getTitle().equals("") ? entry.getTitle() : old.getTitle());
                old.setContent(entry.getContent() != null && !entry.equals("") ? entry.getContent() : old.getContent());
                service.saveEntryy(old);
                return new ResponseEntity<>(old, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
