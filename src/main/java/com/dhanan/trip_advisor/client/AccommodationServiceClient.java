package com.dhanan.trip_advisor.client;

import com.dhanan.trip_advisor.dto.Accomodation;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.client.RestClient;

import java.util.List;

@RequiredArgsConstructor
public class AccommodationServiceClient {

    private final RestClient restClient;

    public List<Accomodation> getAccommodations(String airportCode){
        return this.restClient.get().uri("{airportCode}", airportCode)
                .retrieve()
                .body(new ParameterizedTypeReference<List<Accomodation>>() {
                });

    }

}
