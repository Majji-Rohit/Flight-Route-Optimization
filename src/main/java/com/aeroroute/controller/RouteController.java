package com.aeroroute.controller;

import com.aeroroute.dto.RouteResponse;
import com.aeroroute.service.RouteService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/routes")
public class RouteController {

    private final RouteService routeService;

    public RouteController(RouteService routeService) {
        this.routeService = routeService;
    }

    @GetMapping("/shortest")
    public RouteResponse shortestRoute(
            @RequestParam("source") String source,
            @RequestParam("destination") String destination) {

        return routeService.findRoute(
            source,
            destination,
            false
        );
    }

    @GetMapping("/cheapest")
    public RouteResponse cheapestRoute(
            @RequestParam("source") String source,
            @RequestParam("destination") String destination) {

        return routeService.findRoute(
            source,
            destination,
            true
        );
    }

    @GetMapping("/min-stops")
    public RouteResponse minimumStops(
            @RequestParam("source") String source,
            @RequestParam("destination") String destination) {

        return routeService.findMinimumStops(
            source,
            destination
        );
    }
}
