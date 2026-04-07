# Postman Collection for Microservices Architecture

This directory contains a comprehensive Postman collection for testing the Spring Boot microservices architecture including Roads Service, Map Service, and API Gateway.

## Files Included

- `microservices-postman-collection.json` - The main Postman collection file
- `POSTMAN_COLLECTION_README.md` - This documentation file

## Collection Overview

The Postman collection is organized into the following sections:

### 1. Discovery Service
- **Eureka Dashboard** - Access the Eureka service registry dashboard
- **Health Check** - Check the health status of the discovery service

### 2. API Gateway
- **Health Check** - Verify gateway health status
- **Routes Information** - View configured routes in the gateway
- **Gateway Metrics** - Access gateway performance metrics

### 3. Roads Service
- **Health Check** - Check roads service health
- **Roads in Bounding Box** - Get roads within specified geographic bounds
- **Shortest Path** - Calculate shortest path between two points
- **Intersections in Bounding Box** - Find intersections within geographic bounds
- **Reachability Check - Dijkstra** - Check reachability using Dijkstra algorithm
- **Reachability Check - Connected Components** - Check reachability using connected components
- **Reachability Check - Both Approaches** - Combined reachability analysis

### 4. Map Service
- **Health Check** - Check map service health
- **Map Index Page** - Access the main map interface
- **Map Page with GeoJSON** - View map with embedded GeoJSON data
- **Validate GeoJSON** - Validate GeoJSON data format
- **Error Handling Tests** - Test invalid GeoJSON scenarios

### 5. Integration Tests
- **Full Workflow** - Complete workflow test from GeoJSON validation to road analysis
- **Service Discovery Verification** - Verify all services are properly registered

### 6. Error Handling Tests
- **404 Not Found** - Test handling of non-existent endpoints
- **Missing Required Parameters** - Test behavior with incomplete parameters
- **Invalid HTTP Method** - Test handling of incorrect HTTP methods

### 7. Performance Tests
- **Response Time Checks** - Verify API response times are within acceptable limits

## Environment Variables

The collection uses the following environment variables:

- `gateway_host` - API Gateway host (default: `localhost:9000`)
- `roads_service_host` - Roads Service host (default: `localhost:8080`)
- `map_service_host` - Map Service host (default: `localhost:8080`)
- `discovery_host` - Discovery Service host (default: `localhost:8761`)

## Prerequisites

Before using this collection, ensure you have:

1. **Postman** installed on your machine
2. **Docker** and **Docker Compose** installed
3. All microservices running (see below)

## Starting the Services

To start all services using Docker Compose:

```bash
# Start all services in the background
docker-compose up -d

# View logs to ensure all services are running
docker-compose logs -f
```

To start services individually:

```bash
# Start PostgreSQL database
docker-compose up postgres

# Start Eureka Discovery Service
docker-compose up discovery-service

# Start Roads Service
docker-compose up roads-service

# Start Map Service
docker-compose up map-service

# Start API Gateway
docker-compose up gateway
```

## Importing the Collection

1. Open Postman
2. Click **Import** in the top left corner
3. Select **File** and choose `microservices-postman-collection.json`
4. Click **Import**

## Setting Up Environment

1. In Postman, click the **Environment** dropdown (usually shows "No Environment")
2. Click **Manage Environments**
3. Click **Add**
4. Name your environment (e.g., "Microservices Dev")
5. Add the following variables with appropriate values:

```json
{
  "gateway_host": "localhost:9000",
  "roads_service_host": "localhost:8080", 
  "map_service_host": "localhost:8080",
  "discovery_host": "localhost:8761"
}
```

6. Click **Add** to save the environment
7. Select your environment from the dropdown

## Running Tests

### Individual Tests
1. Expand any folder or request in the collection
2. Click on a specific request
3. Click **Send** to execute the request
4. View the response and test results in the bottom panel

### Running All Tests
1. Click the collection name to select it
2. Click the **Run** button
3. Choose your environment
4. Click **Run [Collection Name]**

### Automated Test Scripts
The collection includes automated test scripts that verify:
- Response status codes
- Response time limits
- JSON response format
- Data validation
- Error handling

## Example Usage

### Testing Roads Service

```bash
# Get roads in a bounding box
GET http://localhost:9000/api/v0/roads/bbox?minLon=10.1700&minLat=36.7800&maxLon=10.1900&maxLat=36.8000

# Calculate shortest path
GET http://localhost:9000/api/v0/roads/shortestpath?startLon=10.1750&startLat=36.7850&endLon=10.1850&endLat=36.7950

# Check reachability
GET http://localhost:9000/api/v0/roads/dijkstra?startLon=10.1750&startLat=36.7850&endLon=10.1850&endLat=36.7950
```

### Testing Map Service

```bash
# Validate GeoJSON
POST http://localhost:9000/api/validate-geojson
Content-Type: application/json

{
  "type": "FeatureCollection",
  "features": [
    {
      "type": "Feature",
      "properties": {},
      "geometry": {
        "type": "Point",
        "coordinates": [10.175, 36.785]
      }
    }
  ]
}

# View map with GeoJSON
GET http://localhost:9000/map?data={"type":"FeatureCollection","features":[{"type":"Feature","properties":{},"geometry":{"type":"Point","coordinates":[10.175,36.785]}}]}&title=Test%20Map
```

## Troubleshooting

### Common Issues

1. **Connection Refused**
   - Ensure all services are running: `docker-compose ps`
   - Check service logs: `docker-compose logs [service-name]`

2. **404 Not Found**
   - Verify the gateway is running and routes are configured
   - Check Eureka dashboard: http://localhost:8761

3. **Database Connection Errors**
   - Ensure PostgreSQL is running and accessible
   - Check database credentials in application properties

4. **Slow Response Times**
   - Check if services are under heavy load
   - Verify database performance
   - Monitor system resources

### Useful Commands

```bash
# Check all running containers
docker-compose ps

# View logs for a specific service
docker-compose logs roads-service

# Restart a specific service
docker-compose restart roads-service

# Stop all services
docker-compose down

# Clean up volumes and images
docker-compose down -v --rmi all
```

## Monitoring and Metrics

The collection includes endpoints for monitoring:

- **Health Checks**: `/actuator/health` for each service
- **Metrics**: `/actuator/metrics` for performance data
- **Routes**: `/actuator/gateway/routes` for gateway configuration

## Contributing

To add new tests or modify existing ones:

1. Edit the `microservices-postman-collection.json` file
2. Test your changes in Postman
3. Ensure all existing tests still pass
4. Document any new endpoints or test cases

## Support

For issues with the Postman collection:

1. Check the troubleshooting section above
2. Verify all services are running correctly
3. Review service logs for errors
4. Ensure your environment variables are configured properly

For issues with the microservices themselves, refer to the individual service documentation.