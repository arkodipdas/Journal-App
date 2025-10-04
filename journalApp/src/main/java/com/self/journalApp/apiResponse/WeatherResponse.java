package com.self.journalApp.apiResponse;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WeatherResponse {


private  Current current;


    @Getter
    @Setter
    public static class Current{

        @JsonProperty("feelslike_c")
        public int feelsLike;



    }







}
