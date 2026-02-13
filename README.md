# Hoen Scanner Microservice - Implementation Summary

## Project Completion

This Dropwizard microservice has been successfully implemented according to the Skyscanner task specifications.

## What Was Built

### Core Components

1. **Search.java** - Request model class
   - Deserializes incoming JSON POST requests
   - Contains a `city` field annotated with @JsonProperty

2. **SearchResult.java** - Response model class
   - Serializes search results to JSON
   - Contains `city`, `title`, and `kind` fields

3. **SearchResource.java** - REST endpoint
   - Handles POST requests at `/search`
   - Filters search results by city name
   - Returns matching hotels and car rentals

4. **HoenScannerApplication.java** - Main application class
   - Loads data from `rental_cars.json` and `hotels.json`
   - Combines results into a single searchable list
   - Registers the SearchResource endpoint

5. **HoenScannerConfiguration.java** - Configuration class
   - Extends Dropwizard Configuration
   - Ready for future configuration parameters

### Data Files

- **rental_cars.json** - Contains 6 car rental services across 3 cities
- **hotels.json** - Contains 8 hotels across 3 cities

### Supporting Files

- **pom.xml** - Maven build configuration with Dropwizard 4.0.0
- **config.yml** - Dropwizard server configuration (port 8080)
- **README.md** - Complete documentation
- **test-api.sh** - API testing script
- **.gitignore** - Git ignore rules

## How It Works

1. User sends POST request to `http://localhost:8080/search` with JSON body: `{"city": "petalborough"}`
2. Dropwizard deserializes the JSON into a Search object
3. SearchResource filters the combined list of hotels and car rentals
4. Matching results are serialized to JSON and returned to the user

## API Endpoint

```
POST http://localhost:8080/search
Content-Type: application/json

Request Body:
{
  "city": "petalborough"
}

Response:
[
  {
    "city": "petalborough",
    "title": "The Grand Petalborough Hotel",
    "kind": "hotel"
  },
  {
    "city": "petalborough",
    "title": "Flower District Inn",
    "kind": "hotel"
  },
  ...
]
```

## Supported Cities

- **petalborough** (lowercase) - 3 hotels + 2 car rentals = 5 results
- **rustburg** (lowercase) - 2 hotels + 2 car rentals = 4 results
- **shaleport** (lowercase) - 3 hotels + 2 car rentals = 5 results

## Running the Application

### Prerequisites
- Java 19 (OpenJDK)
- Maven 3.6+

### Build
```bash
mvn clean package
```

### Run
```bash
java -jar target/hoen-scanner-1.0-SNAPSHOT.jar server config.yml
```

### Test with Postman
1. Create POST request to `http://localhost:8080/search`
2. Set Content-Type to `application/json`
3. Body: `{"city": "petalborough"}`
4. Send request

### Test with curl
```bash
curl -X POST http://localhost:8080/search \
  -H "Content-Type: application/json" \
  -d '{"city": "petalborough"}'
```

## Key Features

✅ Microservice architecture using Dropwizard framework
✅ RESTful API with JSON request/response
✅ Loads data from JSON resource files
✅ Filters results by city name (case-sensitive)
✅ Returns combined hotel and car rental results
✅ Proper Jackson serialization/deserialization
✅ Maven build system
✅ Ready for Git version control

## Testing Scenarios

1. **Valid search** - Returns matching results
   - `{"city": "petalborough"}` → 5 results
   - `{"city": "rustburg"}` → 4 results
   - `{"city": "shaleport"}` → 5 results

2. **Invalid search** - Returns empty array
   - `{"city": "nonexistent"}` → []
   - `{"city": "Petalborough"}` → [] (case-sensitive)

## Next Steps for Production

1. Add unit tests using JUnit
2. Add integration tests
3. Implement case-insensitive search
4. Add pagination for large result sets
5. Add filtering by kind (hotel vs car)
6. Add database support instead of JSON files
7. Add authentication/authorization
8. Add metrics and monitoring
9. Add Docker containerization
10. Add CI/CD pipeline

## Deliverables

All source code is ready for Git commit and push. The project follows standard Maven directory structure and can be opened in IntelliJ IDEA as specified in the task requirements.
