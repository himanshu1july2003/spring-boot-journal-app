package com.example.JournalApp.scheduler;

import com.example.JournalApp.controller.JournalEntry;
import com.example.JournalApp.entity.JavaEntry;
import com.example.JournalApp.entity.User;
import com.example.JournalApp.repo.UserRepoImpl;
import com.example.JournalApp.services.EmailService;
import com.example.JournalApp.services.SentimentAnalysisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;


@Component
public class UserScheduler {
    @Autowired
    private EmailService emailService;

    @Autowired
    private SentimentAnalysisService sentimentAnalysisService;
    @Autowired
    private UserRepoImpl userRepo;

    @Scheduled(cron = "0 * * ? * *")
    public void fetchUsersandSendMails() {


    }
}
//    @Scheduled(cron = "0 * * ? * *")
//    public void fetchUsersandSendMAils()
//    {
//        emailService.sendEmail("shajsharma01@gmail.com","Sentiment for last 7 days","hlooooooooooooooooo");
//        List<User> users=userRepo.getUserForSA();
//        for(User user:users)
//        {
//            List<JavaEntry> entries = user.getEntry();
//            List<String> filtered= entries.stream().filter(x->x.getDate().isAfter(LocalDateTime.now().minus(7, ChronoUnit.DAYS))).map(x->x.getContent()).collect(Collectors.toList());
//            String entry= String.join(" ",filtered);
//            String sentiment=sentimentAnalysisService.getSentiment(entry);
//            emailService.sendEmail("shajsharma01@gmail.com","Sentiment for last 7 days",sentiment);
//        }
//    }
//}
