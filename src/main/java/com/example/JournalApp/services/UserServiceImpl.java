package com.example.JournalApp.services;

import com.example.JournalApp.entity.User;
import com.example.JournalApp.repo.UserRepoImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl {
    @Autowired
    private UserRepoImpl userRepoImpl;
    public List<User> getUsers()
    {
        List<User> data= userRepoImpl.getUserForSA();
        return data;
    }
}
