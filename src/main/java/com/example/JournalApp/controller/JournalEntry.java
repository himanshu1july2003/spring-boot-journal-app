package com.example.JournalApp.controller;

import com.example.JournalApp.entity.JavaEntry;
import org.bson.types.ObjectId;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/_journal")
public class JournalEntry {
    private Map<ObjectId,JavaEntry> entries = new HashMap<>();

    @GetMapping
    public List<JavaEntry> getALL()
    {
        return new ArrayList<>(entries.values());
    }

    @PostMapping
    public boolean createEntry(@RequestBody JavaEntry entry)
    {
        entries.put(entry.getId(),entry);
        return true;
    }
    @GetMapping("id/{myId}")
    public JavaEntry getbyId(@PathVariable Long myId)
    {
        return entries.get(myId);
    }
    @DeleteMapping("id/{myId}")
    public JavaEntry deletebyId(@PathVariable ObjectId myId)
    {
        return entries.remove(myId);
    }
    @PutMapping("id/{myId}")
    public JavaEntry UpdatebyId(@PathVariable ObjectId myId,@RequestBody JavaEntry entry )
    {
        return entries.put(myId,entry);
    }
}
