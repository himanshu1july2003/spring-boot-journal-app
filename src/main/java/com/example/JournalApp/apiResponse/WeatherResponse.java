package com.example.JournalApp.apiResponse;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;

@Getter
@Setter
public class WeatherResponse {


    public Current current;


    @Getter @Setter
    public class Current {

        @JsonProperty("observation_time")
        public String observationTime;
        public int temperature;
        public int feelslike;

    }

//    public class Location {
//        public String name;
//        public String country;
//
//    }
//
//    public class Request {
//        public String type;
//        public String query;
//
//    }

}


