
package com.example.JournalApp.repo;

import com.example.JournalApp.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.actuate.cassandra.CassandraDriverReactiveHealthIndicator;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import java.util.List;

public class UserRepoImpl {
    @Autowired
    private MongoTemplate template;
    public List<User> getUserForSA()
    {
        Query query = new Query();
//        Criteria criteria=new Criteria();
//        query.addCriteria(criteria.orOperator(Criteria.where("sentimentAnalysis").is(true),
//                (Criteria.where("email").regex("^[\\w.-]+@([\\w-]+\\.)+[a-zA-Z]{2,4}$"))));
        // OR
        query.addCriteria(Criteria.where("sentimentAnalysis").is(true));
        query.addCriteria(Criteria.where("email").regex("^[\\w.-]+@([\\w-]+\\.)+[a-zA-Z]{2,4}$"));
        return template.find(query,User.class);

    }
}
