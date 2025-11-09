package com.dhanan.trip_advisor.dto;

import java.util.List;

public record Transporation(List<CarRental> carRentals, List<PublicTransportation> publicTransportations) {
}
