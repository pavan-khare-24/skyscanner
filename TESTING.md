# Hoen Scanner - Testing Guide

## Quick Start Testing

### Step 1: Start the Application

From IntelliJ or command line:
```bash
java -jar target/hoen-scanner-1.0-SNAPSHOT.jar server config.yml
```

You should see:
```
Welcome to Hoen Scanner!
```

### Step 2: Verify the Server is Running

Open a browser and navigate to:
```
http://localhost:8080
```

Or check the admin interface:
```
http://localhost:8081
```

## Testing with Postman

### Test Case 1: Search for Petalborough

**Request:**
```
POST http://localhost:8080/search
Content-Type: application/json

{
  "city": "petalborough"
}
```

**Expected Response (200 OK):**
```json
[
  {
    "city": "petalborough",
    "title": "Petal Rent-a-Car",
    "kind": "rental_car"
  },
  {
    "city": "petalborough",
    "title": "Blossom Auto Rentals",
    "kind": "rental_car"
  },
  {
    "city": "petalborough",
    "title": "The Flowering Garden Hotel",
    "kind": "hotel"
  },
  {
    "city": "petalborough",
    "title": "Petal Plaza Inn",
    "kind": "hotel"
  },
  {
    "city": "petalborough",
    "title": "Botanical Suites",
    "kind": "hotel"
  }
]
```

### Test Case 2: Search for Rustburg

**Request:**
```json
{
  "city": "rustburg"
}
```

**Expected Response:** 4 results (2 rental cars, 2 hotels)

### Test Case 3: Search for Shaleport

**Request:**
```json
{
  "city": "shaleport"
}
```

**Expected Response:** 5 results (2 rental cars, 3 hotels)

### Test Case 4: Case Insensitivity

**Request:**
```json
{
  "city": "PETALBOROUGH"
}
```

**Expected Response:** Same as Test Case 1 (case doesn't matter)

**Request:**
```json
{
  "city": "RuStBuRg"
}
```

**Expected Response:** Same as Test Case 2

### Test Case 5: Non-existent City

**Request:**
```json
{
  "city": "atlantis"
}
```

**Expected Response (200 OK):**
```json
[]
```

### Test Case 6: Empty City Name

**Request:**
```json
{
  "city": ""
}
```

**Expected Response (200 OK):**
```json
[]
```

### Test Case 7: Invalid JSON

**Request:**
```
{
  "city": "petalborough"
  // Missing closing brace
```

**Expected Response:** 400 Bad Request

## Testing with cURL

### Basic Search Commands

```bash
# Petalborough
curl -X POST http://localhost:8080/search \
  -H "Content-Type: application/json" \
  -d '{"city": "petalborough"}'

# Rustburg
curl -X POST http://localhost:8080/search \
  -H "Content-Type: application/json" \
  -d '{"city": "rustburg"}'

# Shaleport
curl -X POST http://localhost:8080/search \
  -H "Content-Type: application/json" \
  -d '{"city": "shaleport"}'

# Non-existent city
curl -X POST http://localhost:8080/search \
  -H "Content-Type: application/json" \
  -d '{"city": "nowhere"}'
```

### Pretty Print JSON Response

```bash
curl -X POST http://localhost:8080/search \
  -H "Content-Type: application/json" \
  -d '{"city": "petalborough"}' | json_pp
```

Or use `jq` for better formatting:
```bash
curl -X POST http://localhost:8080/search \
  -H "Content-Type: application/json" \
  -d '{"city": "petalborough"}' | jq
```

## Automated Testing Script

Create a file called `test_api.sh`:

```bash
#!/bin/bash

BASE_URL="http://localhost:8080/search"

echo "Testing Hoen Scanner API..."
echo "=============================="

# Test 1: Petalborough
echo -e "\n1. Testing Petalborough..."
curl -X POST $BASE_URL \
  -H "Content-Type: application/json" \
  -d '{"city": "petalborough"}' \
  -s | jq 'length'
echo "Expected: 5 results"

# Test 2: Rustburg
echo -e "\n2. Testing Rustburg..."
curl -X POST $BASE_URL \
  -H "Content-Type: application/json" \
  -d '{"city": "rustburg"}' \
  -s | jq 'length'
echo "Expected: 4 results"

# Test 3: Shaleport
echo -e "\n3. Testing Shaleport..."
curl -X POST $BASE_URL \
  -H "Content-Type: application/json" \
  -d '{"city": "shaleport"}' \
  -s | jq 'length'
echo "Expected: 5 results"

# Test 4: Invalid city
echo -e "\n4. Testing invalid city..."
curl -X POST $BASE_URL \
  -H "Content-Type: application/json" \
  -d '{"city": "invalidcity"}' \
  -s | jq 'length'
echo "Expected: 0 results"

# Test 5: Case insensitivity
echo -e "\n5. Testing case insensitivity (RUSTBURG)..."
curl -X POST $BASE_URL \
  -H "Content-Type: application/json" \
  -d '{"city": "RUSTBURG"}' \
  -s | jq 'length'
echo "Expected: 4 results"

echo -e "\n=============================="
echo "Testing complete!"
```

Make it executable and run:
```bash
chmod +x test_api.sh
./test_api.sh
```

## Performance Testing

### Using Apache Bench (ab)

```bash
# Install ab (if not already installed)
# Ubuntu/Debian: sudo apt-get install apache2-utils
# macOS: already included

# Test with 100 requests, 10 concurrent
ab -n 100 -c 10 -p search.json -T application/json \
  http://localhost:8080/search
```

Create `search.json`:
```json
{"city": "petalborough"}
```

## Troubleshooting

### Problem: Connection Refused

**Cause:** Server is not running
**Solution:** Start the application first

### Problem: 404 Not Found

**Cause:** Wrong URL or endpoint
**Solution:** Verify URL is `http://localhost:8080/search` (not `/searches` or other variants)

### Problem: 400 Bad Request

**Cause:** Invalid JSON in request body
**Solution:** Validate JSON syntax, ensure proper quotes and braces

### Problem: Empty Response

**Cause:** City name doesn't match any entries
**Solution:** Check spelling, verify city exists in data files

### Problem: Results Missing

**Cause:** JSON files not loaded properly
**Solution:** Check that files are in `src/main/resources/` and restart application

## Validation Checklist

- [ ] Application starts without errors
- [ ] "Welcome to Hoen Scanner!" appears in logs
- [ ] Petalborough search returns 5 results
- [ ] Rustburg search returns 4 results
- [ ] Shaleport search returns 5 results
- [ ] Invalid city returns empty array
- [ ] Case-insensitive search works (RUSTBURG = rustburg)
- [ ] Both hotels and rental cars appear in results
- [ ] Response includes city, title, and kind fields
- [ ] Invalid JSON returns 400 error

## Next Steps

After successful testing:

1. Commit your changes:
   ```bash
   git add .
   git commit -m "Implement Hoen Scanner microservice"
   ```

2. Push to your repository:
   ```bash
   git push origin main
   ```

3. Submit your repository URL

## Additional Resources

- [Dropwizard Documentation](https://www.dropwizard.io/en/stable/)
- [Postman Learning Center](https://learning.postman.com/)
- [cURL Documentation](https://curl.se/docs/)
- [JSON Specification](https://www.json.org/)
