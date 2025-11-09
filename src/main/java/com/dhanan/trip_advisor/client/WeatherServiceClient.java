package com.dhanan.trip_advisor.client;

import com.dhanan.trip_advisor.dto.Event;
import com.dhanan.trip_advisor.dto.Weather;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.client.RestClient;

import java.util.List;

@RequiredArgsConstructor
public class WeatherServiceClient {

    private final RestClient restClient;

    public Weather geetWeather(String airportCode){
        return this.restClient.get().uri("{airportCode}", airportCode)
                .retrieve()
                .body(Weather.class);

    }
}
