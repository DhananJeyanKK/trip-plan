package com.dhanan.trip_advisor.client;

import com.dhanan.trip_advisor.dto.Flight;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.client.RestClient;

import java.lang.reflect.Type;
import java.util.List;

@RequiredArgsConstructor
public class FlightSearchServiceClient {

    private final RestClient restClient;

    public List<Flight> getFlights(String departure, String arrival){

        return this.restClient.get().uri("/{departure}/{arrival}", departure, arrival)
                .retrieve()
                .body(new ParameterizedTypeReference<List<Flight>>() {
                    @Override
                    public Type getType() {
                        return super.getType();
                    }
                });

    }

}
