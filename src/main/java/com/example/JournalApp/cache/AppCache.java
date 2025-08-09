package com.example.JournalApp.cache;

import com.example.JournalApp.entity.ConfigPOJO;
import com.example.JournalApp.repo.ConfigJournalRepo;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class AppCache {

    @Autowired
    private ConfigJournalRepo repo;

    public Map<String,String > cache=new HashMap<>();
    @PostConstruct
    public void init()
    {
        List<ConfigPOJO> all=repo.findAll();
        for (ConfigPOJO entity:all)
        {
            cache.put(entity.getKey(), entity.getValue());
        }

    }
}
