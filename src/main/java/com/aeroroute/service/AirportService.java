package com.aeroroute.service;

import com.aeroroute.model.Airport;
import com.aeroroute.repository.AirportRepository;

import org.springframework.stereotype.Service;
import org.springframework.data.domain.Sort;

import java.util.List;

@Service
public class AirportService {

    private final AirportRepository airportRepository;

    public AirportService(AirportRepository airportRepository) {
        this.airportRepository = airportRepository;
    }

    public List<Airport> getAllAirports() {

        return airportRepository.findAll(
            Sort.by("airportCode")
        );
    }
}
