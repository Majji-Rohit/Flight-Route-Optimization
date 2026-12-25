package com.aeroroute.repository;

import com.aeroroute.model.Airport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AirportRepository
        extends JpaRepository<Airport, String> {

}
