package com.dhanan.trip_advisor.client;

import com.dhanan.trip_advisor.dto.Accomodation;
import com.dhanan.trip_advisor.dto.LocalRecommendations;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.client.RestClient;

import java.util.List;

@RequiredArgsConstructor
public class LocalRecommondationServiceClient {

    private final RestClient restClient;

    public LocalRecommendations getLocalRecommondation(String airportCode){
        return this.restClient.get().uri("{airportCode}", airportCode)
                .retrieve()
                .body(LocalRecommendations.class);

    }

}
