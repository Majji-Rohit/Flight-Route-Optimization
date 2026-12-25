package com.aeroroute.service;

import com.aeroroute.model.Flight;
import com.aeroroute.repository.FlightRepository;

import org.springframework.stereotype.Service;
import org.springframework.data.domain.Sort;

import java.util.List;

@Service
public class FlightService {

    private final FlightRepository flightRepository;

    public FlightService(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    public List<Flight> getAllFlights() {

        return flightRepository.findAll(
            Sort.by("flightId")
        );
    }
}
