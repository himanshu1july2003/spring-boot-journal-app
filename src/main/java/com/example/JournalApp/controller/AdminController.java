package com.example.JournalApp.controller;

import com.example.JournalApp.entity.User;
import com.example.JournalApp.services.UserServive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    UserServive service;
    @GetMapping("/all-users")
    public List<User> getAll()
    {
        return service.getAll();
    }
    @PostMapping("/create-admin")
    public void makeAdmin(@RequestBody User user )
    {

        service.saveADmin(user);
    }
}
