-- MySQL dump 10.13  Distrib 9.6.0, for macos26.4 (arm64)
--
-- Host: 127.0.0.1    Database: flight_route_db
-- ------------------------------------------------------
-- Server version	9.6.0

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `Airlines`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Airlines` (
  `airline_id` int NOT NULL AUTO_INCREMENT,
  `airline_code` varchar(5) NOT NULL,
  `airline_name` varchar(100) NOT NULL,
  PRIMARY KEY (`airline_id`),
  UNIQUE KEY `airline_code` (`airline_code`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `Airports`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Airports` (
  `airport_code` varchar(10) NOT NULL,
  `airport_name` varchar(100) NOT NULL,
  `city` varchar(50) NOT NULL,
  `latitude` decimal(9,6) DEFAULT NULL,
  `longitude` decimal(9,6) DEFAULT NULL,
  `timezone` varchar(50) NOT NULL DEFAULT 'Asia/Kolkata',
  PRIMARY KEY (`airport_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `Flights`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Flights` (
  `flight_id` int NOT NULL AUTO_INCREMENT,
  `source` varchar(10) NOT NULL,
  `destination` varchar(10) NOT NULL,
  `distance` int NOT NULL,
  `fare` decimal(10,2) NOT NULL,
  PRIMARY KEY (`flight_id`),
  KEY `source` (`source`),
  KEY `destination` (`destination`),
  CONSTRAINT `flights_ibfk_1` FOREIGN KEY (`source`) REFERENCES `Airports` (`airport_code`),
  CONSTRAINT `flights_ibfk_2` FOREIGN KEY (`destination`) REFERENCES `Airports` (`airport_code`),
  CONSTRAINT `flights_chk_1` CHECK ((`distance` > 0)),
  CONSTRAINT `flights_chk_2` CHECK ((`fare` > 0)),
  CONSTRAINT `flights_chk_3` CHECK ((`source` <> `destination`))
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `ScheduledFlights`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `ScheduledFlights` (
  `scheduled_flight_id` int NOT NULL AUTO_INCREMENT,
  `airline_id` int NOT NULL,
  `flight_number` varchar(10) NOT NULL,
  `source` varchar(10) NOT NULL,
  `destination` varchar(10) NOT NULL,
  `departure_datetime` datetime NOT NULL,
  `arrival_datetime` datetime NOT NULL,
  `distance` int NOT NULL,
  `fare` decimal(10,2) NOT NULL,
  PRIMARY KEY (`scheduled_flight_id`),
  UNIQUE KEY `uq_scheduled_flight` (`airline_id`,`flight_number`,`departure_datetime`),
  KEY `idx_source_departure` (`source`,`departure_datetime`),
  KEY `idx_destination_arrival` (`destination`,`arrival_datetime`),
  CONSTRAINT `fk_schedule_airline` FOREIGN KEY (`airline_id`) REFERENCES `Airlines` (`airline_id`),
  CONSTRAINT `fk_schedule_destination` FOREIGN KEY (`destination`) REFERENCES `Airports` (`airport_code`),
  CONSTRAINT `fk_schedule_source` FOREIGN KEY (`source`) REFERENCES `Airports` (`airport_code`),
  CONSTRAINT `chk_schedule_airports` CHECK ((`source` <> `destination`)),
  CONSTRAINT `chk_schedule_distance` CHECK ((`distance` > 0)),
  CONSTRAINT `chk_schedule_fare` CHECK ((`fare` > 0)),
  CONSTRAINT `chk_schedule_time` CHECK ((`arrival_datetime` > `departure_datetime`))
) ENGINE=InnoDB AUTO_INCREMENT=25 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-25 13:55:39
