package com.aeroroute.algorithm;

import com.aeroroute.model.Flight;
import com.aeroroute.dto.RouteResponse;

import java.math.BigDecimal;
import java.util.*;

import org.springframework.stereotype.Component;

@Component
public class BFSAlgorithm {

    private record Edge(
        String destination,
        int distance,
        BigDecimal fare
    ) {}

    public Optional<RouteResponse> findRoute(
            List<Flight> flights,
            String source,
            String destination) {

        Map<String, List<Edge>> graph = new HashMap<>();

        for (Flight flight : flights) {

            graph.computeIfAbsent(
                flight.getSource(),
                key -> new ArrayList<>()
            ).add(new Edge(
                flight.getDestination(),
                flight.getDistance(),
                flight.getFare()
            ));

            graph.computeIfAbsent(
                flight.getDestination(),
                key -> new ArrayList<>()
            ).add(new Edge(
                flight.getSource(),
                flight.getDistance(),
                flight.getFare()
            ));
        }

        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();

        Map<String, String> previous = new HashMap<>();
        Map<String, Edge> previousEdge = new HashMap<>();

        queue.add(source);
        visited.add(source);

        while (!queue.isEmpty()) {

            String current = queue.poll();

            if (current.equals(destination)) {
                break;
            }

            for (Edge edge : graph.getOrDefault(
                    current, List.of())) {

                if (visited.add(edge.destination())) {

                    previous.put(
                        edge.destination(),
                        current
                    );

                    previousEdge.put(
                        edge.destination(),
                        edge
                    );

                    queue.add(edge.destination());
                }
            }
        }

        if (!visited.contains(destination)) {
            return Optional.empty();
        }

        List<String> route = new ArrayList<>();

        long totalDistance = 0;
        BigDecimal totalFare = BigDecimal.ZERO;

        String current = destination;

        while (!current.equals(source)) {

            route.add(current);

            Edge edge = previousEdge.get(current);

            totalDistance += edge.distance();
            totalFare = totalFare.add(edge.fare());

            current = previous.get(current);
        }

        route.add(source);
        Collections.reverse(route);

        int numberOfFlights = route.size() - 1;

        return Optional.of(new RouteResponse(
            source,
            destination,
            "MIN_STOPS",
            List.copyOf(route),
            totalDistance,
            totalFare,
            numberOfFlights,
            Math.max(0, numberOfFlights - 1)
        ));
    }
}
