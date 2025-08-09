package com.example.JournalApp.entity;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "config")
@Data
public class ConfigPOJO {
    private String key;
    private String value;
}
