Spring Cloud Microservices Demo
=============================

A minimal multi-module Spring Boot project that demonstrates basic microservices patterns:

- discovery-service: Eureka server
- api-gateway: Spring Cloud Gateway with Eureka discovery
- roads-service: REST/JPA service (PostgreSQL with PostGIS)
- map-service: simple REST service (Gateway-backed routing)

The project is a Maven multi-module setup. The root pom.xml defines the modules and common
properties. Each service has its own module with Spring Boot configuration and a dedicated
application.properties (and docker profile variants).

- Project structure
- Architecture & Visuals
- roads-service: data access with JPA, Postgres, PostGIS, REST APIs
- map-service: simple REST service (Gateway-backed routing)
- discovery-service: Eureka server for service registration and discovery
- api-gateway: gateway that routes requests to the other services
- roads-service: data access with JPA, Postgres, PostGIS, REST APIs
- map-service: lightweight REST service with Eureka client
- discovery-service: Eureka server for service registration and discovery
- api-gateway: gateway that routes requests to the other services

Key tech stack
- Java 17
- Maven
- Spring Boot 4.x
- Spring Cloud (2025.1.0 line) with Netflix Eureka
- Spring Web, WebFlux (gateway), Thymeleaf (map-service UI)
- PostgreSQL + PostGIS (roads-service)
- Prometheus/Grafana (via docker-compose, optional)

Prerequisites
- JDK 17 or compatible
- Maven
- Optional for Docker-based development: Docker and Docker Compose

Local development options
1) Run with Maven (native Spring Boot builds)
- Build and run all modules:
  mvn clean install
- Run individual services (examples):
  mvn -f pom.xml -pl roads-service spring-boot:run
  mvn -f pom.xml -pl map-service spring-boot:run
  mvn -f pom.xml -pl discovery-service spring-boot:run
  mvn -f pom.xml -pl api-gateway spring-boot:run
- The services will pick up config from their application.properties files. For docker profile,
  you can activate the docker profile (see docker-specific properties in each module).

2) Run with Docker Compose (recommended for a quick, isolated environment)
- Prerequisites: Docker and Docker Compose
- Start all services (and a Postgres container with PostGIS) in one command:
  docker-compose up --build
- The docker-compose.yaml defines the following services and ports on the host:
  discovery-service: http://localhost:8761
  gateway (api-gateway): http://localhost:9000
- Note: Roads-service and Map-service are exposed only to the internal Docker network via
  Docker Compose. If you want to access them from the host, expose ports in docker-compose.yaml
  (modify the file accordingly) and re-run.
- When finished: docker-compose down -v

Configuration highlights
- discovery-service (Eureka):
  - port 8761 (host)
  - health: http://localhost:8761/actuator/health
- api-gateway:
  - port 9000 (host) when using docker-compose; 3000 when running natively
  - gateway routes are discovered via Eureka (default behavior in this repo is to use the
    Netflix Eureka client and gateway discovery)
- roads-service:
  - in docker profile: server.port is managed by docker setup; DB: Postgres (hostnames via docker network)
  - native: server.port=8080 (as per application.properties in this repo's non-docker mode);
    DB: jdbc:postgresql://localhost:5432/roads with user/password in properties
- map-service:
  - port 0 (dynamic) in properties to allow dynamic binding in development; docker profile uses docker networking

- Architecture Diagram: see diagrams/architecture.svg for an overview of components and interactions between discovery service, gateway, and microservices.
- Notes and caveats
- The root pom imports spring-cloud-dependencies 2025.1.0, and uses Java 17 as the baseline.
- Roads service depends on PostgreSQL with PostGIS extensions; docker-compose provides an initial
  database with the required extensions via init.sql.
- The docker-compose.yaml uses a dedicated postgres container (pgrouting/postgis stack) and a
  dockerized Eureka gateway stack for quick local experiments. See the file for wiring details.
- If you add new services or modify dependencies, keep changes small and focused.
- Update README with simple how-to steps for new developers and ensure the sample runs in a minimal
  setup (Maven or Docker Compose).
- Architecture Diagram: diagrams/architecture.svg
- The root pom imports spring-cloud-dependencies 2025.1.0, and uses Java 17 as the baseline.
- Roads service depends on PostgreSQL with PostGIS extensions; docker-compose provides an initial
  database with the required extensions via init.sql.
- The docker-compose.yaml uses a dedicated postgres container (pgrouting/postgis stack) and a
  dockerized Eureka gateway stack for quick local experiments. See the file for wiring details.

How to contribute
- If you add new services or modify dependencies, keep changes small and focused.
- Update README with simple how-to steps for new developers and ensure the sample runs in a minimal
  setup (Maven or Docker Compose).

License
- This project is a sample and may be used for educational purposes. Please review licenses in
  each module if you plan to reuse components in production.
