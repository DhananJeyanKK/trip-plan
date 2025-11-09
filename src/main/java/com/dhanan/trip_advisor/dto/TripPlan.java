package com.dhanan.trip_advisor.dto;

import java.util.List;

public record TripPlan(String airportCode,
                       List<Accomodation> accomodations,
                       Weather weather,
                       List<Event> events,
                       LocalRecommendations localRecommendations,
                       Transporation transporation) {
}
