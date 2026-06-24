# BFHL API - Setup and Run Guide

Complete step-by-step guide to build, run, and deploy the BFHL API.

## Table of Contents

1. [Local Setup](#local-setup)
2. [Running Tests](#running-tests)
3. [Running the Application](#running-the-application)
4. [Testing the API](#testing-the-api)
5. [Deployment](#deployment)
6. [Troubleshooting](#troubleshooting)

## Local Setup

### Prerequisites

- **Java 17+** installed
  - Check: `java -version`
  - Download: https://www.oracle.com/java/technologies/downloads/#java17
  
- **Maven 3.6+** installed
  - Check: `mvn -version`
  - Download: https://maven.apache.org/download.cgi
  
- **Git** installed (for version control)
  - Check: `git --version`
  - Download: https://git-scm.com/

### Step 1: Clone or Download Project

**Option A: Using Git**
```bash
git clone <your-github-repo-url>
cd bajaj
```

**Option B: Manual Download**
- Download the project files
- Navigate to the project directory

### Step 2: Verify Project Structure

Ensure you have these files in the root directory:
```
bajaj/
├── pom.xml
├── Procfile
├── system.properties
├── README.md
├── DEPLOYMENT_GUIDE.md
├── SETUP_AND_RUN.md
├── test-api.sh
├── test-api.ps1
└── src/
    ├── main/
    │   ├── java/com/chitkara/...
    │   └── resources/
    └── test/
        └── java/com/chitkara/...
```

### Step 3: Install Dependencies

```bash
mvn clean install
```

This will:
- Download all Maven dependencies
- Compile the source code
- Install the project to local Maven repository

**Expected Output:**
```
...
[INFO] BUILD SUCCESS
[INFO] Total time: XX.XXs
```

## Running Tests

### Run All Tests

```bash
mvn test
```

**Expected Output:**
```
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
[INFO] Running com.chitkara.service.BFHLServiceTest
[INFO] Tests run: 11, Failures: 0, Errors: 0, Skipped: 0
[INFO] Running com.chitkara.controller.BFHLControllerTest
[INFO] Tests run: 10, Failures: 0, Errors: 0, Skipped: 0
[INFO] -------------------------------------------------------
[INFO] BUILD SUCCESS
```

### Run Specific Test Class

**Run only service tests:**
```bash
mvn test -Dtest=BFHLServiceTest
```

**Run only controller tests:**
```bash
mvn test -Dtest=BFHLControllerTest
```

### Run Single Test Method

```bash
mvn test -Dtest=BFHLServiceTest#testExampleA
```

### View Test Coverage

```bash
mvn test
```

Test report location: `target/surefire-reports/`

## Running the Application

### Option 1: Using Maven (Easiest)

```bash
mvn spring-boot:run
```

**Console Output:**
```
  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_|\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 
 :: Spring Boot ::                (v3.2.0)

2024-06-24 10:30:00.000  INFO 12345 --- [           main] com.chitkara.BFHLApplication
 ...
 ° Tomcat started on port(s): 8080 (http) with context path ''
 ° Started BFHLApplication in X.XXX seconds
```

### Option 2: Build JAR and Run

```bash
# Build JAR
mvn clean package

# Run JAR
java -jar target/bfhl-api-1.0.0.jar
```

### Option 3: Build and Run with Maven Wrapper (if available)

```bash
./mvnw spring-boot:run
```

### Verify Application Started

Open another terminal and test:
```bash
curl http://localhost:8080/bfhl/health
```

**Expected Response:**
```
BFHL API is running
```

### Stopping the Application

Press `Ctrl+C` in the terminal where the application is running.

## Testing the API

### Using curl (Terminal)

**Test Example A:**
```bash
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["a", "1", "334", "4", "R", "$"]}'
```

**Test Example B:**
```bash
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["2", "a", "y", "4", "&", "-", "*", "5", "92", "b"]}'
```

**Test Example C:**
```bash
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["A", "ABCD", "DOE"]}'
```

### Using Postman

1. **Create POST Request**
   - URL: `http://localhost:8080/bfhl`
   - Method: `POST`
   - Headers: `Content-Type: application/json`

2. **Add Body** (raw JSON)
   ```json
   {
     "data": ["a", "1", "334", "4", "R", "$"]
   }
   ```

3. **Send Request**
4. **View Response**

### Using Test Scripts (Windows)

**PowerShell Script:**
```bash
# Test local API
.\test-api.ps1

# Test deployed API
.\test-api.ps1 -BaseUrl "https://your-deployed-api.com"
```

### Using Test Scripts (Linux/Mac)

**Bash Script:**
```bash
# Test local API
bash test-api.sh

# Test deployed API
bash test-api.sh https://your-deployed-api.com
```

### Using Postman Collection

You can import all test cases into Postman:

1. Create collection "BFHL API"
2. Add 3 POST requests for Examples A, B, C
3. Save and run collection

## Deployment

### Pre-Deployment Checklist

- [ ] All tests pass: `mvn test`
- [ ] Build successful: `mvn clean package`
- [ ] Verify JAR exists: `target/bfhl-api-1.0.0.jar`
- [ ] `system.properties` contains `java.runtime.version=17`
- [ ] Code committed to GitHub
- [ ] Repository is public or shared with deployment platform

### Quick Deployment Steps

**For Railway (Recommended):**
1. Go to https://railway.app
2. Create new project
3. Connect GitHub repository
4. Railway auto-deploys
5. Copy public URL

**For Render:**
1. Go to https://render.com
2. Create new web service
3. Connect GitHub repository
4. Set build: `mvn clean package`
5. Set start: `java -jar target/bfhl-api-1.0.0.jar`
6. Deploy

See [DEPLOYMENT_GUIDE.md](DEPLOYMENT_GUIDE.md) for detailed instructions.

## Configuration

### Local Configuration

Edit `src/main/resources/application.properties`:

```properties
spring.application.name=bfhl-api
server.port=8080

# Customize these values
bfhl.user.full-name=john_doe
bfhl.user.dob=17091999
bfhl.user.email=john@xyz.com
bfhl.user.roll-number=ABCD123

logging.level.root=INFO
logging.level.com.chitkara=DEBUG
```

### Production Configuration (Environment Variables)

When deployed, set environment variables instead:
```
SPRING_APPLICATION_NAME=bfhl-api
BFHL_USER_FULL_NAME=john_doe
BFHL_USER_DOB=17091999
BFHL_USER_EMAIL=john@xyz.com
BFHL_USER_ROLL_NUMBER=ABCD123
```

## Development Workflow

### Making Code Changes

1. **Stop running application** (Ctrl+C)
2. **Make changes** to source code
3. **Run tests**: `mvn test`
4. **Rebuild and restart**: `mvn spring-boot:run`

### Debugging

**Enable debug logging:**
```properties
logging.level.com.chitkara=DEBUG
```

**Add breakpoint in IDE and run:**
```bash
mvn spring-boot:run -Dspring-boot.run.jvmArguments="-Xdebug -Xrunjdwp:transport=dt_socket,server=y,suspend=y,address=5005"
```

## Troubleshooting

### Java Version Issues

**Error:** `Unsupported major.minor version`

**Solution:** Ensure Java 17 installed
```bash
java -version  # Should show 17.x.x
javac -version # Should show 17.x.x
```

### Maven Not Found

**Error:** `'mvn' is not recognized`

**Solution:** 
1. Add Maven to PATH
2. Or use full path: `C:\Program Files\Apache\maven\bin\mvn`

### Port Already in Use

**Error:** `Port 8080 is already in use`

**Solution A:** Kill process using port 8080
```bash
# Windows
netstat -ano | findstr :8080
taskkill /PID <PID> /F

# Linux/Mac
lsof -i :8080
kill -9 <PID>
```

**Solution B:** Change port in `application.properties`
```properties
server.port=8081
```

### Tests Failing

**Check:**
1. Ensure Java 17: `java -version`
2. Clear Maven cache: `mvn clean`
3. Rebuild: `mvn clean package`

### Application Won't Start

**Check logs for errors:**
1. Look at console output
2. Check `target/logs/` directory
3. Verify dependencies: `mvn dependency:tree`

### API Endpoint Returns 404

**Verify:**
1. Application is running on correct port
2. URL is exactly `/bfhl` (case-sensitive)
3. Try health endpoint: `http://localhost:8080/bfhl/health`

## Next Steps

1. **Local Testing**: Run the application and test with all 3 examples
2. **Deploy**: Follow DEPLOYMENT_GUIDE.md
3. **Submit**: Submit your API URL in the required form

## Support

- Spring Boot Docs: https://spring.io/projects/spring-boot
- Maven Docs: https://maven.apache.org/
- Java 17 Docs: https://docs.oracle.com/en/java/javase/17/

## Quick Commands Reference

```bash
# Clean build
mvn clean package

# Run tests
mvn test

# Run application
mvn spring-boot:run

# Build JAR
mvn clean package

# Run JAR
java -jar target/bfhl-api-1.0.0.jar

# Check Java version
java -version

# Check Maven version
mvn -version

# View dependency tree
mvn dependency:tree

# Skip tests during build
mvn clean package -DskipTests
```

## Tips and Tricks

1. **Speed up builds**: Use `-DskipTests` to skip tests
2. **Clean workspace**: `mvn clean` removes all generated files
3. **Parallel builds**: `mvn -T 1C clean package` (1C = 1 core per thread)
4. **Update dependencies**: `mvn versions:display-dependency-updates`

---

**Happy coding! 🚀**
