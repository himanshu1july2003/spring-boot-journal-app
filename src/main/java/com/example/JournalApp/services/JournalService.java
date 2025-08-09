package com.example.JournalApp.services;

import com.example.JournalApp.entity.JavaEntry;
import com.example.JournalApp.entity.User;
import com.example.JournalApp.repo.JournalEntryRepo;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.beans.JavaBean;    
import java.util.List;
import java.util.Optional;

@Service
public class JournalService {

    @Autowired
    private JournalEntryRepo repo;

    @Autowired
    private UserServive uservice;
    @Transactional
    public void saveEntry(JavaEntry entry, String username) {
       try {
           User user=uservice.findByUserName((username));
           JavaEntry saved= repo.save(entry);
           user.getEntry().add(saved);
           uservice.oldsaveUser(user);
       }catch (Exception e)
       {
           System.out.println(e );
           throw new RuntimeException("An error occured:", e);
       }

    }
    public void saveEntryy(JavaEntry entry) {

        repo.save(entry);
    }

    public List<JavaEntry> getAll() {
        return repo.findAll();
    }

    // ✅ Get by ID
    public JavaEntry getById(ObjectId id) {
        return repo.findById(id).orElse(null);
    }

    // ✅ Delete by ID
    public void deleteById(ObjectId id, String username) {
        User user=uservice.findByUserName((username));
        boolean remove= user.getEntry().removeIf(x->x.getId().equals(id));
        if(remove) {
            uservice.oldsaveUser(user);
            repo.deleteById(id);
        }
    }

    // ✅ Update by ID
    public JavaEntry updateById(ObjectId id, JavaEntry entry) {
        entry.setId(id);
        return repo.save(entry);
    }
    public Optional<JavaEntry> findId(ObjectId id)
    {
        return repo.findById(id);
    }
}
