package com.example.JournalApp.services;

import com.example.JournalApp.apiResponse.WeatherResponse;
import com.example.JournalApp.cache.AppCache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class           WeatherService {

    @Autowired
    private AppCache api;

    @Value("${weather}")
    private String apikey;
//    private final String api="https://api.weatherstack.com/current?access_key=API_KEY&query=CITY";

    @Autowired
    private RedisService redisService;
    @Autowired
    private RestTemplate restTemplate;
    public WeatherResponse getWeather(String city) {
        String key = "weather_of_" + city;
        WeatherResponse weatherResponse = redisService.get(key, WeatherResponse.class);

        if (weatherResponse != null) {
            System.out.println("✅ Data from Redis: " + weatherResponse);
            return weatherResponse;
        }

        System.out.println("❌ Not in Redis. Calling API for city: " + city);

        String finalAPI = api.cache.get("weatherApi").replace("CITY", city).replace("API_KEY", apikey);
        System.out.println("Final API: " + finalAPI);

        ResponseEntity<WeatherResponse> response = restTemplate.exchange(finalAPI, HttpMethod.GET, null, WeatherResponse.class);
        WeatherResponse body = response.getBody();

        if (body != null) {
            System.out.println("✅ Fetched from API: " + body);
            redisService.set(key, body, 300L);
            System.out.println("✅ Cached to Redis key: " + key);
        } else {
            System.out.println("⚠️ API returned null");
        }

        return body;
    }

//    public WeatherResponse getWeather(String city) {
//
//        WeatherResponse weatherResponse=redisService.get("weather_of_"+city, WeatherResponse.class);
//        if(weatherResponse!=null)
//        {
//
//            return weatherResponse;
//        }
//        String finalAPI=api.cache.get("weatherApi").replace("CITY",city).replace("API_KEY",apikey);
//        ResponseEntity<WeatherResponse> response = restTemplate.exchange(finalAPI, HttpMethod.GET, null, WeatherResponse.class);
//        WeatherResponse body=response.getBody();
//        if(body != null)
//        {
//            redisService.set("weather_of_"+city,body, 300l);
//        }
//        return body;
//    }


}
