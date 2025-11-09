package com.dhanan.trip_advisor.service;

import com.dhanan.trip_advisor.client.*;
import com.dhanan.trip_advisor.dto.TripPlan;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

@Service
@RequiredArgsConstructor
public class TripPlanService {

    public static final Logger log = LoggerFactory.getLogger(TripPlanService.class);

    private final EventServiceClient eventServiceClient;

    private final AccommodationServiceClient accommodationServiceClient;

    private final TransportationServiceClient transportationServiceClient;

    private final WeatherServiceClient weatherServiceClient;

    private final LocalRecommondationServiceClient localRecommondationServiceClient;

    private final ExecutorService executorService;

    public TripPlan getTripPlan(String airportCode){

        var events = this.executorService.submit(()->this.eventServiceClient.getEvents(airportCode));
        var weather = this.executorService.submit(()->this.weatherServiceClient.geetWeather(airportCode));
        var accommodations = this.executorService.submit(()->
                this.accommodationServiceClient.getAccommodations(airportCode));
        var transportation = this.executorService.submit(()->
                this.transportationServiceClient.getTransportation(airportCode));
        var localRecommendations = this.executorService.submit(()->
                this.localRecommondationServiceClient.getLocalRecommondation(airportCode));

        return new TripPlan(airportCode,
                getOrElse(accommodations, Collections.emptyList()),
                getOrElse(weather, null),
                getOrElse(events, Collections.emptyList()),
                getOrElse(localRecommendations, null),
                getOrElse(transportation, null)
                );
    }

    private <T> T getOrElse(Future<T> future, T defaultValue){
        try{
            return  future.get();
        }catch (Exception exception){
            log.error("error", exception);
        }
        return defaultValue;
    }
}
