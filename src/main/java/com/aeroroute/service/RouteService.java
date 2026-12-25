package com.aeroroute.service;

import com.aeroroute.algorithm.DijkstraAlgorithm;
import com.aeroroute.algorithm.BFSAlgorithm;
import com.aeroroute.dto.RouteResponse;
import com.aeroroute.repository.AirportRepository;
import com.aeroroute.repository.FlightRepository;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Locale;

@Service
public class RouteService {

    private final AirportRepository airportRepository;
    private final FlightRepository flightRepository;
    private final DijkstraAlgorithm dijkstraAlgorithm;
    private final BFSAlgorithm bfsAlgorithm;

    public RouteService(
            AirportRepository airportRepository,
            FlightRepository flightRepository,
            DijkstraAlgorithm dijkstraAlgorithm,
            BFSAlgorithm bfsAlgorithm) {

        this.airportRepository = airportRepository;
        this.flightRepository = flightRepository;
        this.dijkstraAlgorithm = dijkstraAlgorithm;
        this.bfsAlgorithm = bfsAlgorithm;
    }

    private String validateAirport(
            String code, String type) {

        code = code.trim().toUpperCase(Locale.ROOT);

        if (!airportRepository.existsById(code)) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Invalid " + type + " airport"
            );
        }

        return code;
    }

    public RouteResponse findRoute(
            String source,
            String destination,
            boolean cheapest) {

        source = validateAirport(source, "source");
        destination = validateAirport(
            destination, "destination"
        );

        return dijkstraAlgorithm.findRoute(
            flightRepository.findAll(),
            source,
            destination,
            cheapest
        ).orElseThrow(() ->
            new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "No route available"
            )
        );
    }

    public RouteResponse findMinimumStops(
            String source,
            String destination) {

        source = validateAirport(source, "source");
        destination = validateAirport(
            destination, "destination"
        );

        return bfsAlgorithm.findRoute(
            flightRepository.findAll(),
            source,
            destination
        ).orElseThrow(() ->
            new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "No route available"
            )
        );
    }
}
