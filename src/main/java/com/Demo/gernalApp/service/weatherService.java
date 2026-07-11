package com.Demo.gernalApp.service;

import com.Demo.gernalApp.apiResponse.weatherResponse;
import com.Demo.gernalApp.cache.AppCache;
import com.Demo.gernalApp.constants.placeHolders;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class weatherService {
    @Value("${weather.api.key}")
    private String apiKey;

    @Autowired
    private RestTemplate RestTemplate;

    @Autowired
    private AppCache appCache;

    @Autowired
    private redisService redisService;

    public weatherResponse getWeather(String city){
        weatherResponse weatherResponse = redisService.get("Weather_of:" + city, weatherResponse.class);
        if(weatherResponse != null){
            return weatherResponse;
        }
        else{
            String api = appCache.APP_CACHE.get(AppCache.keys.weather_api.toString());
            String finalAPI = api
                    .replace(placeHolders.CITY, city)
                    .replace(placeHolders.API_KEY, apiKey);
            ResponseEntity<weatherResponse> response = RestTemplate.exchange(finalAPI, HttpMethod.GET, null, weatherResponse.class);
            weatherResponse body = response.getBody();
            if(body != null){
                redisService.set("Weather_of:" + city,body,300l);
            }
            return body;
        }
    }
}
