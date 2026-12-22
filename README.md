# MockServerPractice

A hands-on practice project demonstrating **WireMock mock server integration** with **Selenium UI tests** and **REST Assured API tests**, built around a JPMC Banking demo application.

---

## Project Overview

This project simulates a real-world QA automation setup where:
- **UI is ready but API is not** → WireMock stubs replace the real API
- **API is ready but UI is not** → REST Assured tests hit the API directly
- **Both ready** → Full suite runs Selenium + REST Assured together

---

## Tech Stack

| Tool | Purpose |
|------|---------|
| Java 21 | Programming language |
| Maven | Build and dependency management |
| Selenium 4 | UI/browser automation |
| WireMock 3 | Mock server for API simulation |
| REST Assured 5 | API test automation |
| TestNG 7 | Test framework |
| Spring Boot 3 | Demo backend API (developer side) |
| Python http.server | Serve static web app locally |

---

## Project Structure

```
MockServerPractice/
├── banking-api/                        # Spring Boot real API (port 8081)
│   ├── src/main/java/com/jpmc/banking/
│   │   └── controller/                 # AuthController, AccountController, etc.
│   └── swagger.yaml                    # API documentation for QA
├── webapp/                             # 4-page JPMC Banking web app
│   ├── index.html                      # Login, Account Summary, Transfer, Transactions
│   ├── app.js                          # API calls to mock/real server
│   └── style.css
├── src/
│   ├── main/java/com/seleniumproject/
│   │   ├── pages/                      # Page Object Model classes
│   │   └── utils/                      # WireMockStubs, MockConfig, StartMockServer
│   └── test/java/com/seleniumproject/
│       ├── base/                       # BaseTest (Selenium), ApiBaseTest (REST Assured)
│       ├── tests/                      # Selenium UI tests
│       └── api/                        # REST Assured API tests
├── swagger.yaml                        # Swagger for mock server APIs
└── COMMANDS.md                         # All run commands reference
```

---

## Web Application Pages

| Page | Description |
|------|-------------|
| Login | Username/password authentication |
| Account Summary | Account number and balance display |
| Transfer Money | Money transfer with success/failure scenarios |
| Transaction History | List of recent transactions |

---

## API Endpoints (Mock + Real)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/auth/login | Login — returns success or 401 |
| GET | /api/accounts/summary | Account number and balance |
| POST | /api/transfer | Transfer — success or 400 insufficient funds |
| GET | /api/transactions | Transaction history list |

---

## Test Suite

### Selenium UI Tests (10 tests)
- Login page header verification
- Login success with valid credentials
- Login failure with invalid credentials
- Account summary — account number and balance
- Transfer money — success and failure scenarios

### REST Assured API Tests (7 tests)
- POST /api/auth/login → 200 success
- POST /api/auth/login → 401 invalid credentials
- GET /api/accounts/summary → 200 with account data
- POST /api/transfer → 200 success
- POST /api/transfer → 400 insufficient funds
- GET /api/transactions → 200 with transaction list
- GET /api/transactions → 401 unauthorized

---

## How to Run

### Prerequisites
- Java 21
- Maven
- Python 3
- Chrome browser

### Run UI Tests Only
```powershell
# Terminal 1 — start web app
cd webapp
python -m http.server 3000

# Terminal 2 — run Selenium tests (WireMock auto starts)
mvn test "-Dsurefire.suiteXmlFiles=src/test/resources/testng/testng.xml"
```

### Run API Tests Only
```powershell
mvn test "-Dsurefire.suiteXmlFiles=src/test/resources/testng/testng-api.xml"
```

### Run All Tests
```powershell
# Start web app first
cd webapp && python -m http.server 3000

# Run all suites
mvn test
```

### Run Against Real API (Spring Boot)
```powershell
# Terminal 1 — start real API
cd banking-api
mvn spring-boot:run

# Change baseURI in ApiBaseTest.java to http://localhost:8081
# Then run API tests
mvn test "-Dsurefire.suiteXmlFiles=src/test/resources/testng/testng-api.xml"
```

---

## Key Concepts Demonstrated

- **WireMock stub priority** — `atPriority(1)` for specific, `atPriority(5)` for generic
- **CORS handling** — OPTIONS preflight stubs for browser compatibility
- **Feature flag** — `use.mock=true/false` in env.properties to switch environments
- **Auto start/stop** — WireMock starts/stops automatically via TestNG `@BeforeSuite/@AfterSuite`
- **JSON body files** — `__files/mockjson/` for clean request bodies in REST Assured
- **Page Object Model** — separate page classes for each UI page
- **Explicit Wait** — `WebDriverWait` for async API responses in Selenium
- **Dual test suites** — separate testng.xml files for UI and API tests
