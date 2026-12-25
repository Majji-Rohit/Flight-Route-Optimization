package com.aeroroute.dto;

import java.math.BigDecimal;
import java.util.List;

public record RouteResponse(
    String source,
    String destination,
    String optimizationType,
    List<String> route,
    long totalDistance,
    BigDecimal totalFare,
    int numberOfFlights,
    int numberOfStops
) {
}
