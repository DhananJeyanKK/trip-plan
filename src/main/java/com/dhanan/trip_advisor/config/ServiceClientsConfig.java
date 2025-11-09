package com.dhanan.trip_advisor.config;

import com.dhanan.trip_advisor.client.*;
import com.dhanan.trip_advisor.dto.Weather;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class ServiceClientsConfig {

    public static final Logger log = LoggerFactory.getLogger(ServiceClientsConfig.class);

    @Bean
    public AccommodationServiceClient accommodationServiceClient(@Value("${accommodation.service.url}") String url){
        return new AccommodationServiceClient(buildRestClient(url));
    }


    @Bean
    public EventServiceClient eventServiceClient(@Value("${event.service.url}") String url){
        return new EventServiceClient(buildRestClient(url));
    }

    @Bean
    public FlightReservationServiceClient flightReservationServiceClient(@Value("${flight-reservation.service.url}") String url){
        return new FlightReservationServiceClient(buildRestClient(url));
    }

    @Bean
    public FlightSearchServiceClient flightSearchServiceClient(@Value("${flight-search.service.url}") String url){
        return new FlightSearchServiceClient(buildRestClient(url));
    }

    @Bean
    public LocalRecommondationServiceClient localRecommondationServiceClient(@Value("${local-recommendation.service.url}") String url){
        return new LocalRecommondationServiceClient(buildRestClient(url));
    }

    @Bean
    public TransportationServiceClient transportationServiceClient(@Value("${transportation.service.url}") String url){
        return new TransportationServiceClient(buildRestClient(url));
    }

    @Bean
    public WeatherServiceClient weatherServiceClient(@Value("${weather.service.url}") String url){
        return new WeatherServiceClient(buildRestClient(url));
    }


    private RestClient buildRestClient(String baseUrl) {
        log.info("base url {}", baseUrl);

        return RestClient.builder().baseUrl(baseUrl).build();

    }

}
