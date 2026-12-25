package com.aeroroute.repository;

import com.aeroroute.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FlightRepository
        extends JpaRepository<Flight, Integer> {

}
