package com.aeroroute.algorithm;

import com.aeroroute.model.Flight;
import com.aeroroute.dto.RouteResponse;

import java.math.BigDecimal;
import java.util.*;

import org.springframework.stereotype.Component;

@Component
public class DijkstraAlgorithm {

    private record Edge(
        String destination,
        int distance,
        BigDecimal fare
    ) {}

    private record Node(
        String airport,
        BigDecimal cost
    ) {}

    public Optional<RouteResponse> findRoute(
            List<Flight> flights,
            String source,
            String destination,
            boolean cheapest) {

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

        Map<String, BigDecimal> costs = new HashMap<>();
        Map<String, String> previous = new HashMap<>();
        Map<String, Edge> previousEdge = new HashMap<>();

        PriorityQueue<Node> queue = new PriorityQueue<>(
            Comparator.comparing(Node::cost)
        );

        costs.put(source, BigDecimal.ZERO);
        queue.add(new Node(source, BigDecimal.ZERO));

        while (!queue.isEmpty()) {

            Node current = queue.poll();

            if (current.cost().compareTo(
                    costs.get(current.airport())) > 0) {
                continue;
            }

            if (current.airport().equals(destination)) {
                break;
            }

            for (Edge edge : graph.getOrDefault(
                    current.airport(), List.of())) {

                BigDecimal weight = cheapest
                    ? edge.fare()
                    : BigDecimal.valueOf(edge.distance());

                BigDecimal newCost =
                    current.cost().add(weight);

                BigDecimal oldCost =
                    costs.get(edge.destination());

                if (oldCost == null ||
                    newCost.compareTo(oldCost) < 0) {

                    costs.put(edge.destination(), newCost);

                    previous.put(
                        edge.destination(),
                        current.airport()
                    );

                    previousEdge.put(
                        edge.destination(),
                        edge
                    );

                    queue.add(new Node(
                        edge.destination(),
                        newCost
                    ));
                }
            }
        }

        if (!costs.containsKey(destination)) {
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
            cheapest ? "CHEAPEST" : "SHORTEST",
            List.copyOf(route),
            totalDistance,
            totalFare,
            numberOfFlights,
            Math.max(0, numberOfFlights - 1)
        ));
    }
}
