# AeroRoute - Flight Route Optimization System

A Java-based flight route optimization system that retrieves
airport and flight data from MySQL and calculates optimal
routes using Dijkstra's algorithm.

## Features

- MySQL database integration using JDBC
- Graph representation using adjacency lists
- Shortest-distance route calculation
- Cheapest-fare route calculation
- Dijkstra's algorithm with PriorityQueue
- Case-insensitive airport codes
- Input validation
- Environment-based database password configuration
- Maven-based dependency management

## Technologies

- Java 25
- Apache Maven
- MySQL
- JDBC
- Java Collections Framework
- Graph Data Structures
- Dijkstra's Algorithm
- Git and GitHub

## Project Structure

```text
FlightRouteOptimization/
├── pom.xml
├── README.md
├── .gitignore
└── src/
    ├── main/
    │   ├── java/com/aeroroute/
    │   │   ├── DatabaseConnection.java
    │   │   ├── AirportDAO.java
    │   │   ├── FlightDAO.java
    │   │   └── FlightRouteOptimization.java
    │   └── resources/
    └── test/java/com/aeroroute/
```

## Database

Database name: flight_route_db

Tables:

- Airports
- Flights

The current dataset contains 7 airports and 13 flight connections.

## Requirements

- Java 25
- Apache Maven
- MySQL Server
- Configured flight_route_db database
- MySQL application user: flight_app

## How to Run

Configure the DB_PASSWORD environment variable.

Compile the project:

```bash
mvn clean compile
```

Test database connectivity:

```bash
mvn exec:exec -Dexec.executable=java '-Dexec.args=-cp %classpath com.aeroroute.DatabaseConnection'
```

Run the application:

```bash
mvn exec:exec -Dexec.executable=java '-Dexec.args=-cp %classpath com.aeroroute.FlightRouteOptimization'
```

## Sample Result

Source: DEL
Destination: COK

Route: DEL -> BLR -> COK

- Shortest distance: 2230 km
- Cheapest fare: INR 9200
- Number of flights: 2
- Number of stops: 1

## Algorithm Complexity

Time Complexity: O((V + E) log V) for a simple graph.

Space Complexity: O(V + E).

V represents airports and E represents flight connections.

## Planned Enhancements

- Spring Boot backend
- REST APIs
- Directed flight network
- Airline and flight schedules
- Minimum-stop route calculation
- Fastest route calculation
- Layover validation
- Alternative route recommendations
- Interactive web interface
- Flight route visualization
- Automated testing
- Deployment

Note: Flight records are simulated project data,
not real-time airline information.

## AeroRoute V2 - Spring Boot Backend

### Technologies
- Java 25
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- REST APIs

### Features
- Airport and flight information retrieval
- Shortest distance using Dijkstra
- Cheapest fare using Dijkstra
- Minimum stops using BFS
- Airport validation
- Case-insensitive input
- Structured JSON responses
- Environment-based database credentials

### REST API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/health | Application health |
| GET | /api/airports | List airports |
| GET | /api/flights | List flights |
| GET | /api/routes/shortest | Minimum distance |
| GET | /api/routes/cheapest | Minimum fare |
| GET | /api/routes/min-stops | Minimum stops |

Example request:

    /api/routes/cheapest?source=DEL&destination=COK

### Running the Application

Configure the DB_PASSWORD environment variable.

    mvn clean compile
    mvn spring-boot:run

Server: http://localhost:8080

### Testing
- 7 airport records verified
- 13 flight records verified
- 11 manual route API test cases passed

### Current Limitations
- Simulated flight data
- Undirected flight network
- No scheduled departure and arrival times
- Automated tests pending


## Advanced Database Setup

The database contains four tables:

- Airports: 7 airports with coordinates and timezone.
- Airlines: 4 simulated airlines.
- Flights: 13 original flight records.
- ScheduledFlights: 24 simulated scheduled flights.

### Database Initialization

The database directory contains:

- schema.sql: Table definitions, constraints and indexes.
- seed.sql: Sample records.

Import schema.sql first, followed by seed.sql,
into a newly created empty MySQL database.

### Scheduled Flight Features

- Directed flight connections.
- Multiple departure times.
- Airline information.
- Departure and arrival datetime.
- Overnight flights.
- SQL-based flight duration calculation.
- SQL-based layover validation.
- Composite indexes for schedule searches.

The sample schedules use January 1-2, 2027,
with all times interpreted as IST (Asia/Kolkata).

The data is simulated and does not represent
live airline schedules or fares.

Schedule-aware Java route optimization is
under development.

