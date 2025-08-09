package com.example.JournalApp.repo;

import com.example.JournalApp.entity.ConfigPOJO;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ConfigJournalRepo extends MongoRepository<ConfigPOJO, ObjectId> {
}
