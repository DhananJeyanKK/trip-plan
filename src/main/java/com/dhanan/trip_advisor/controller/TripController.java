package com.dhanan.trip_advisor.controller;

import com.dhanan.trip_advisor.dto.FlightReservationResponse;
import com.dhanan.trip_advisor.dto.TripPlan;
import com.dhanan.trip_advisor.dto.TripReservationRequest;
import com.dhanan.trip_advisor.service.TripPlanService;
import com.dhanan.trip_advisor.service.TripReservationService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("trip")
public class TripController {

    public static final Logger log = LoggerFactory.getLogger(TripController.class);

    private final TripPlanService tripPlanService;

    private final TripReservationService tripReservationService;

    @GetMapping("{airportCode}")
    public TripPlan planTrip(@PathVariable String airportCode){
        log.info("airport code: {}, is Virtual : {}", airportCode, Thread.currentThread().isVirtual());
        return this.tripPlanService.getTripPlan(airportCode);
    }

    @PostMapping("reserve")
    public FlightReservationResponse reserveFlight(@RequestBody TripReservationRequest reservationRequest){
        return this.tripReservationService.reserve(reservationRequest);
    }


}
