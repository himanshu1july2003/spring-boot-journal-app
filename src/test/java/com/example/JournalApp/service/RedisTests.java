package com.example.JournalApp.service;

import com.example.JournalApp.apiResponse.WeatherResponse;
import com.example.JournalApp.services.RedisService;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.couchbase.AutoConfigureDataCouchbase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

@SpringBootTest
public class RedisTests {

    @Autowired
    private RedisTemplate redisTemplate;

    
    @Autowired
    private RedisService redisService;
    @Test
    public void testManualSetAndGetWeatherResponse() {
        // ✅ Step 1: Create WeatherResponse object
        WeatherResponse weatherResponse = new WeatherResponse();
        WeatherResponse.Current current = weatherResponse.new Current(); // inner class instance banana padta hai

        current.setObservationTime("03:30 PM");
        current.setTemperature(32);
        current.setFeelslike(35);

        weatherResponse.setCurrent(current);

        // ✅ Step 2: Set in Redis
        redisService.set("weather_of_Mumbai", weatherResponse, 300L);

        // ✅ Step 3: Get from Redis
        WeatherResponse result = redisService.get("weather_of_Mumbai", WeatherResponse.class);

        // ✅ Step 4: Print result
        System.out.println("🔁 Redis Value:");
        if (result != null && result.getCurrent() != null) {
            System.out.println("Observation Time: " + result.getCurrent().getObservationTime());
            System.out.println("Temperature: " + result.getCurrent().getTemperature());
            System.out.println("Feels Like: " + result.getCurrent().getFeelslike());
        } else {
            System.out.println("❌ Failed to retrieve from Redis");
        }
    }
}

//    @Disabled
//    void testSendMail()
//    {
//        redisTemplate.opsForValue().set("email","himanshu1july2003@gmail.com");
//        //Object email = redisTemplate.opsForValue().get("salary");
//        //System.out.println(email);
//    }

