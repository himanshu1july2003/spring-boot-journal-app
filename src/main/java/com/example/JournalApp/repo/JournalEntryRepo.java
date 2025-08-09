package com.example.JournalApp.repo;


import com.example.JournalApp.entity.JavaEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface JournalEntryRepo extends MongoRepository<JavaEntry, ObjectId> {

}
