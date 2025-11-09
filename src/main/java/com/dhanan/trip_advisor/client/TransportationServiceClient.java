package com.dhanan.trip_advisor.client;

import com.dhanan.trip_advisor.dto.Transporation;
import com.dhanan.trip_advisor.dto.Weather;
import lombok.RequiredArgsConstructor;
import org.springframework.web.client.RestClient;

@RequiredArgsConstructor
public class TransportationServiceClient {

    private final RestClient restClient;

    public Transporation getTransportation(String airportCode){
        return this.restClient.get().uri("{airportCode}", airportCode)
                .retrieve()
                .body(Transporation.class);

    }
}
