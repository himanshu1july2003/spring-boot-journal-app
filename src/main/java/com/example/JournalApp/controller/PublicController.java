package com.example.JournalApp.controller;

import com.example.JournalApp.entity.User;
import com.example.JournalApp.services.UserDetail;
import com.example.JournalApp.services.UserServive;
import com.example.JournalApp.utils.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;

@RestController
@RequestMapping("/public")
public class PublicController {

    private static final Logger log = LoggerFactory.getLogger(PublicController.class);
    @Autowired
    private UserServive servive;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private UserDetail userDetail;
    @Autowired
    private JwtUtil jwtUtil;

    @GetMapping("/health")
    public String health() {
        return "ok";
    }

    @PostMapping("/create-user")
    public ResponseEntity<?> createUser(@RequestBody User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword())); // ✅ encode password
        user.setRoles(Arrays.asList("USER")); // ✅ set default role
        servive.save(user); // ✅ save in DB
        return ResponseEntity.ok("User created");
    }
//    @PostMapping("/signup")
//    public String signup(@RequestBody User user)
//    {
//        //
//    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User user)
    {
        try{
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword()));
            UserDetails details= userDetail.loadUserByUsername(user.getUsername());
            String jwt=jwtUtil.generateToken(details.getUsername());
            return  new ResponseEntity<>(jwt, HttpStatus.OK);
        }catch (Exception e)
        {
            log.error("Exception occured while createAuthenticationToken"+e);
            return new ResponseEntity<>("Incorrect username/pass",HttpStatus.BAD_REQUEST);
        }
    }
}
