package com.self.journalApp.service;

import com.self.journalApp.apiResponse.WeatherResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class WeatherService {


    @Value("${weather.api.key}")
    private String apikey;


     private String API="http://api.weatherapi.com/v1/current.json?key=API_KEY&q=CITY";

     @Autowired
     private RestTemplate restTemplate;

     public WeatherResponse report(String city)
    {
        String finalAPI=API.replace("API_KEY",apikey).replace("CITY",city);
        ResponseEntity<WeatherResponse> response=restTemplate.exchange(finalAPI, HttpMethod.GET,null, WeatherResponse.class);
        WeatherResponse body=response.getBody();
        return body;
    }

}
