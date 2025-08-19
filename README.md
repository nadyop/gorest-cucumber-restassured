# GoRest API Test Automation

[GoRest API](https://gorest.co.in) using Cucumber BDD framework with Java and REST Assured

## Prerequisites

- **Java 11** or higher
- **Maven 3.6+**
- **GoRest API Token**

## Quick Setup

### 1. Clone the Project

### 2. Install Dependencies
```bash
mvn clean install
```
### 3. Get GoRest API Token
1. Visit [https://gorest.co.in](https://gorest.co.in)
2. Sign up/Login 
3. Generate your access token

### 4. Configure API Token
1. Copy your token from gorest
2. Edit `src/test/resources/config.properties` and replace `YOUR_ACCESS_TOKEN` with your actual token:
   ```properties
   gorest.api.token=YOUR_ACCESS_TOKEN
   ```
   
### 5. Run Tests
```bash
# Run all tests
mvn test

# Run specific test
mvn test -Dtest=CucumberRun
```

```
Directly run from CucumberRun.java class
```


## Test Reports

After running tests, HTML reports are generated at (open with browser):
```
target/cucumber-report.html
```
