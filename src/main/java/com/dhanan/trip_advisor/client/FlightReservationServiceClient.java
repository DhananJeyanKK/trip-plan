package com.dhanan.trip_advisor.client;

import com.dhanan.trip_advisor.dto.FlightReservationRequest;
import com.dhanan.trip_advisor.dto.FlightReservationResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.client.RestClient;

@RequiredArgsConstructor
public class FlightReservationServiceClient {

    private final RestClient client;

    public FlightReservationResponse reserve(FlightReservationRequest reservationRequest){
        return this.client.post().body(reservationRequest)
                .retrieve()
                .body(FlightReservationResponse.class);
    }

}
