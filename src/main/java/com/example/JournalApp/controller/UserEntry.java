package com.example.JournalApp.controller;

import com.example.JournalApp.apiResponse.WeatherResponse;
import com.example.JournalApp.entity.User;
import com.example.JournalApp.services.UserServiceImpl;
import com.example.JournalApp.services.UserServive;
import com.example.JournalApp.services.WeatherService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.neo4j.Neo4jProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserEntry {


    @Autowired
    private WeatherService wservice;
    @Autowired
    private UserServive servive;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserServiceImpl IMPLservice;

    @GetMapping("/debug-users")
    public List<User> debugUsers() {

        return servive.getAll();
    }
//    @GetMapping("/{username}")
//    public ResponseEntity<?> getByUsername(@PathVariable String username) {
//        try {
//            User user = servive.findByUserName(username);
//            return ResponseEntity.ok(user);
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User Not Found");
//        }
//    }

    @GetMapping
    public ResponseEntity<?> getGreeting()
    {
        Authentication auth=SecurityContextHolder.getContext().getAuthentication();
        WeatherResponse resp=wservice.getWeather("Delhi");
        String greeting="";
        if(resp!=null)
        {
            greeting="Weather feels like: "+ resp.getCurrent().getFeelslike();
        }
        return new ResponseEntity<>("hi "+auth.getName() + greeting , HttpStatus.OK);
    }
    @PutMapping
    public ResponseEntity<?> updateUser(@RequestBody User user) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String loggedInUsername = auth.getName();

        User datainDB = servive.findByUserName(loggedInUsername);

        if (datainDB == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }
        datainDB.setUsername(user.getUsername());
        datainDB.setPassword(passwordEncoder.encode(user.getPassword()));
        servive.save(datainDB);
        if (!user.getPassword().startsWith("$2a$")) {
            datainDB.setPassword(passwordEncoder.encode(user.getPassword()));
        } else {
            datainDB.setPassword(user.getPassword()); // already encoded
        }

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/userImpl")
    public List<User> getUserImpl()
    {
        return IMPLservice.getUsers();
    }
}
