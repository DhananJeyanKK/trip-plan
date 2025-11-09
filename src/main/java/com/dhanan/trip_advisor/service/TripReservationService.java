package com.dhanan.trip_advisor.service;

import com.dhanan.trip_advisor.client.FlightReservationServiceClient;
import com.dhanan.trip_advisor.client.FlightSearchServiceClient;
import com.dhanan.trip_advisor.dto.Flight;
import com.dhanan.trip_advisor.dto.FlightReservationRequest;
import com.dhanan.trip_advisor.dto.FlightReservationResponse;
import com.dhanan.trip_advisor.dto.TripReservationRequest;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Comparator;

@Service
@RequiredArgsConstructor
public class TripReservationService {

    public static final Logger log = LoggerFactory.getLogger(TripReservationService.class);

    private final FlightReservationServiceClient flightReservationServiceClient;

    private final FlightSearchServiceClient flightSearchServiceClient;


    public FlightReservationResponse reserve(TripReservationRequest request){

        var flights = this.flightSearchServiceClient.getFlights(request.departure(), request.arrival());

        var bestDeal = flights.stream().min(Comparator.comparingInt(Flight::price));

        var flight = bestDeal.orElseThrow(()->  new IllegalStateException("no flights found"));

        var reservationRequest = new FlightReservationRequest(request.departure(),
                request.arrival(), flight.flightNumber(), request.date());

        return this.flightReservationServiceClient.reserve(reservationRequest);

    }



}
