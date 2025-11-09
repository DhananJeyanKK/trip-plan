package com.dhanan.trip_advisor;

import com.dhanan.trip_advisor.dto.Accomodation;
import com.dhanan.trip_advisor.dto.FlightReservationRequest;
import com.dhanan.trip_advisor.dto.FlightReservationResponse;
import com.dhanan.trip_advisor.dto.Weather;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.client.RestClient;

import java.time.LocalDate;
import java.util.List;

public class RestClientTests {

    public static final Logger log = LoggerFactory.getLogger(RestClientTests.class);

    @Test
    void simpleGet(){

        var restClient = RestClient.create(); //Thread safe - We can reuse same restclient thorught out / connection pooling

        var response = restClient.get().uri("http://localhost:7070/sec02/weather/LAS")
                .retrieve()
                .body(Weather.class);

        log.info("response {}", response);

    }

    @Test
    void baseUrl(){

        var restClient = RestClient.builder()
                .baseUrl("http://localhost:7070/sec02/weather/").build();
                //Thread safe - We can reuse same restclient thorught out / connection pooling

        var response = restClient.get().uri("{airportCode}","LAS")
                .retrieve()
                .body(Weather.class);

        log.info("response {}", response);

    }

    @Test
    void listResponse(){

        var restClient = RestClient.builder()
                .baseUrl("http://localhost:7070/sec02/accommodations/").build();
        //Thread safe - We can reuse same restclient thorught out / connection pooling

        var response = restClient.get().uri("{airportCode}","LAS")
                .retrieve()
                .body(new ParameterizedTypeReference<List<Accomodation>>() {
                });

        log.info("response {}", response);

    }

    @Test
    void postRequest(){

        var restClient = RestClient.builder()
                .baseUrl("http://localhost:7070/sec03/flight/reserve/").build();
        //Thread safe - We can reuse same restclient thorught out / connection pooling

        var request = new FlightReservationRequest("ATL", "LAS", "UA789", LocalDate.now());

        var response = restClient.post().
        body(request)
                //.header("token", "value")

                .retrieve()
                .body(FlightReservationResponse.class);

        log.info("response {}", response);

    }



}
