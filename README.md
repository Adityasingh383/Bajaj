# BFHL API - Chitkara Interview Round

REST API built with Spring Boot that processes an array of data and categorizes elements into different types.

## Project Overview

This API implements the BFHL (Backend For Frontend - Home Login?) specification, accepting an array of mixed data types and returning categorized results with specific calculations.

## Features

- ✅ REST API with POST endpoint at `/bfhl`
- ✅ Data categorization (numbers, alphabets, special characters)
- ✅ Even/Odd number separation
- ✅ Alphabetic case conversion (uppercase)
- ✅ Sum calculation
- ✅ Alternating caps concatenation in reverse order
- ✅ Comprehensive test coverage (Unit + Integration tests)
- ✅ Service layer with interface
- ✅ Request/Response DTOs
- ✅ Exception handling
- ✅ CORS support

## Tech Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Maven**
- **JUnit 5**
- **Mockito**
- **AssertJ**
- **Lombok**

## Project Structure

```
src/
├── main/
│   ├── java/com/chitkara/
│   │   ├── BFHLApplication.java          # Main Spring Boot class
│   │   ├── controller/
│   │   │   └── BFHLController.java       # REST controller
│   │   ├── service/
│   │   │   ├── BFHLService.java          # Service interface
│   │   │   └── impl/
│   │   │       └── BFHLServiceImpl.java   # Service implementation
│   │   └── dto/
│   │       ├── RequestDTO.java           # Request DTO
│   │       └── ResponseDTO.java          # Response DTO
│   └── resources/
│       └── application.properties        # Configuration
└── test/
    ├── java/com/chitkara/
    │   ├── service/
    │   │   └── BFHLServiceTest.java      # Service unit tests
    │   └── controller/
    │       └── BFHLControllerTest.java   # Controller integration tests
```

## Building & Running Locally

### Prerequisites
- Java 17 or higher
- Maven 3.6+

### Build
```bash
mvn clean package
```

### Run
```bash
mvn spring-boot:run
```

The API will be available at `http://localhost:8080`

## API Documentation

### Endpoint

**POST** `/bfhl`

### Request Format

```json
{
  "data": ["a", "1", "334", "4", "R", "$"]
}
```

### Response Format

```json
{
  "is_success": true,
  "user_id": "john_doe_17091999",
  "email": "john@xyz.com",
  "roll_number": "ABCD123",
  "odd_numbers": ["1"],
  "even_numbers": ["334", "4"],
  "alphabets": ["A", "R"],
  "special_characters": ["$"],
  "sum": "339",
  "concat_string": "Ra"
}
```

### Response Fields

| Field | Type | Description |
|-------|------|-------------|
| `is_success` | Boolean | Success status of the operation |
| `user_id` | String | Format: `{full_name_ddmmyyyy}` (lowercase) |
| `email` | String | User email |
| `roll_number` | String | College roll number |
| `odd_numbers` | Array | Odd numbers from input (as strings) |
| `even_numbers` | Array | Even numbers from input (as strings) |
| `alphabets` | Array | Alphabetic elements converted to uppercase |
| `special_characters` | Array | Special characters/symbols |
| `sum` | String | Sum of all numbers in the input |
| `concat_string` | String | Alphabets in reverse with alternating capitalization |

## Examples

### Example A: Mixed Data

**Request:**
```json
{
  "data": ["a", "1", "334", "4", "R", "$"]
}
```

**Response:**
```json
{
  "is_success": true,
  "user_id": "john_doe_17091999",
  "email": "john@xyz.com",
  "roll_number": "ABCD123",
  "odd_numbers": ["1"],
  "even_numbers": ["334", "4"],
  "alphabets": ["A", "R"],
  "special_characters": ["$"],
  "sum": "339",
  "concat_string": "Ra"
}
```

### Example B: With Multiple Special Characters

**Request:**
```json
{
  "data": ["2", "a", "y", "4", "&", "-", "*", "5", "92", "b"]
}
```

**Response:**
```json
{
  "is_success": true,
  "user_id": "john_doe_17091999",
  "email": "john@xyz.com",
  "roll_number": "ABCD123",
  "odd_numbers": ["5"],
  "even_numbers": ["2", "4", "92"],
  "alphabets": ["A", "Y", "B"],
  "special_characters": ["&", "-", "*"],
  "sum": "103",
  "concat_string": "ByA"
}
```

### Example C: Only Strings

**Request:**
```json
{
  "data": ["A", "ABCD", "DOE"]
}
```

**Response:**
```json
{
  "is_success": true,
  "user_id": "john_doe_17091999",
  "email": "john@xyz.com",
  "roll_number": "ABCD123",
  "odd_numbers": [],
  "even_numbers": [],
  "alphabets": ["A", "ABCD", "DOE"],
  "special_characters": [],
  "sum": "0",
  "concat_string": "EoDdCbAa"
}
```

## Configuration

Edit `application.properties` to customize:

```properties
bfhl.user.full-name=john_doe
bfhl.user.dob=17091999
bfhl.user.email=john@xyz.com
bfhl.user.roll-number=ABCD123
```

## Testing

### Run All Tests
```bash
mvn test
```

### Run Specific Test Class
```bash
mvn test -Dtest=BFHLServiceTest
mvn test -Dtest=BFHLControllerTest
```

### Test Coverage

**Service Layer Tests (BFHLServiceTest)**
- Example A scenario validation
- Example B scenario validation
- Example C scenario validation
- Empty array handling
- Only numbers input
- Only alphabets input
- Only special characters input
- Alternating caps logic verification
- Sum calculation verification
- Case sensitivity validation
- Large numbers handling

**Controller Layer Tests (BFHLControllerTest)**
- All example scenarios via HTTP
- Response structure validation
- Numbers returned as strings
- Empty array handling
- Health check endpoint
- CORS configuration

## Hosting Instructions

### Option 1: Railway (Recommended)

1. **Create Railway Account**
   - Visit [railway.app](https://railway.app)
   - Sign up with GitHub

2. **Prepare Project**
   - Add `system.properties` in project root:
     ```
     java.runtime.version=17
     ```
   - Ensure `pom.xml` has the correct Java version

3. **Deploy**
   - Connect your GitHub repository
   - Select the repository
   - Railway auto-detects Maven project and deploys

4. **Environment Variables**
   - Add environment variables in Railway dashboard:
     - `BFHL_USER_FULL_NAME=john_doe`
     - `BFHL_USER_DOB=17091999`
     - `BFHL_USER_EMAIL=john@xyz.com`
     - `BFHL_USER_ROLL_NUMBER=ABCD123`

5. **Access API**
   - Railway provides a public URL
   - Your API will be at: `https://<railway-url>/bfhl`

### Option 2: Render

1. **Create Render Account**
   - Visit [render.com](https://render.com)
   - Sign up with GitHub

2. **Create New Web Service**
   - Connect GitHub repository
   - Build command: `mvn clean package`
   - Start command: `java -jar target/bfhl-api-1.0.0.jar`

3. **Set Environment Variables**
   - Same as Railway (above)

4. **Access API**
   - Render provides a public URL
   - Your API will be at: `https://<render-url>/bfhl`

### Option 3: Heroku (Deprecated but still works)

1. **Create Procfile** in project root:
   ```
   web: java $JAVA_OPTS -jar target/bfhl-api-1.0.0.jar -Dserver.port=$PORT
   ```

2. **Create system.properties**:
   ```
   java.runtime.version=17
   ```

3. **Deploy** via Heroku CLI or GitHub integration

## Deployment Checklist

- [ ] Code tested locally with `mvn test`
- [ ] Build successful with `mvn clean package`
- [ ] `system.properties` added for Java 17
- [ ] Environment variables configured in hosting provider
- [ ] Health endpoint `/bfhl/health` returns 200
- [ ] Test with Example A, B, C requests
- [ ] All responses have correct field names (snake_case)
- [ ] Numbers returned as strings
- [ ] Alternating caps concatenation working correctly

## API Health Check

**GET** `/bfhl/health`

**Response:**
```
BFHL API is running
```

## Error Handling

- **400 Bad Request**: Invalid JSON structure
- **500 Internal Server Error**: Server processing error
- Graceful error handling with appropriate HTTP status codes

## Key Implementation Details

### Alternating Caps Logic

The `concat_string` is generated by:
1. Collecting all alphabetic characters from input
2. Reversing the list
3. Applying alternating capitalization (uppercase, lowercase, uppercase, ...)

**Example:** `["a", "b", "c"]` → `['a', 'b', 'c']` → `['c', 'b', 'a']` → `"CbA"`

### Number Processing

- Single or multi-digit numeric strings are parsed as numbers
- Even/Odd classification based on modulo operation
- All numbers summed and returned as string

### Special Characters

- Any character that's not alphanumeric is classified as special character
- Preserved as-is in the response

## Author

Chitkara University - Interview Round Solution

## Version

1.0.0
