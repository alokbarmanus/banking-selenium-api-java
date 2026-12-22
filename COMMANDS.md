# MockServerPractice — Commands Reference

---

## 1. Download Dependencies

```powershell
cd "D:\Development Projects\Repos\alokbarmanny\MockServerPractice"
mvn dependency:resolve
```

---

## 2. Start Web App (HTML Login Page)

```powershell
cd "D:\Development Projects\Repos\alokbarmanny\MockServerPractice\webapp"
python -m http.server 3000
```

Open browser → http://localhost:3000

> Keep this terminal open while testing

---

## 3. Start Mock Server (WireMock)

Open a NEW terminal:

```powershell
cd "D:\Development Projects\Repos\alokbarmanny\MockServerPractice"
mvn test-compile; mvn "exec:java" "-Dexec.mainClass=com.seleniumproject.utils.StartMockServer" "-Dexec.classpathScope=test"
```

Mock server runs on → http://localhost:8089

> Press ENTER in this terminal to stop mock server

---

## 4. View All Mock Server Requests

Open browser → http://localhost:8089/__admin/requests

---

## 5. Run All Tests (UI + API together)

```powershell
cd "D:\Development Projects\Repos\alokbarmanny\MockServerPractice"
mvn test
```

---

## 6. Run UI Tests Only (Selenium)

```powershell
mvn test "-DsuiteXmlFile=src/test/resources/testng/testng.xml"
```

---

## 7. Run API Tests Only (REST Assured)

```powershell
mvn test "-DsuiteXmlFile=src/test/resources/testng/testng-api.xml"
```

---

## 8. Run Specific Test Class

```powershell
mvn test "-Dtest=LoginPageTest"
```

---

## 9. Run Specific Test Method

```powershell
mvn test "-Dtest=LoginPageTest#loginSuccessTest"
```

---

## 8. Compile Only

```powershell
mvn compile
mvn test-compile
```

---

## 9. Clean Build

```powershell
mvn clean install
```

---

## 10. Start Banking API (Spring Boot — Developer App)

Open a NEW terminal:

```powershell
cd "D:\Development Projects\Repos\alokbarmanny\MockServerPractice\banking-api"
mvn spring-boot:run
```

API runs on → http://localhost:8081

> Keep this terminal open while testing against real API

---

## 11. Download Dependencies for Banking API

```powershell
cd "D:\Development Projects\Repos\alokbarmanny\MockServerPractice\banking-api"
mvn dependency:resolve
```

---

## 12. Stop Banking API

```
Press Ctrl+C in the terminal where Spring Boot is running
```

---

## Ports Used

| Service          | Port | URL                                          |
|------------------|------|----------------------------------------------|
| Web App (UI)     | 3000 | http://localhost:3000                        |
| Mock Server      | 8089 | http://localhost:8089                        |
| Mock Admin UI    | 8089 | http://localhost:8089/__admin/requests       |
| Banking API      | 8081 | http://localhost:8081                        |
| Jenkins / Other  | 8080 | (already in use — do not use)               |

---

## Banking API Endpoints

| Method | Endpoint                   | Description              |
|--------|----------------------------|--------------------------|
| POST   | /api/auth/login            | Login with credentials   |
| GET    | /api/accounts/summary      | Get account balance      |
| POST   | /api/transfer              | Transfer money           |
| GET    | /api/transactions          | Get transaction history  |

---

## Order to Start — UI Tests Only (Selenium)

```
Terminal 1 → cd webapp && python -m http.server 3000
Terminal 2 → mvn test "-mvn test "-Dsurefire.suiteXmlFiles=src/test/resources/testng/testng-api.xml"
             (WireMock auto starts/stops — no manual start needed)
```

---

## Order to Start — API Tests Only (REST Assured against Mock)

```
Terminal 1 → start mock server manually (Section 3)
Terminal 2 → mvn test "-DsuiteXmlFile=src/test/resources/testng/testng-api.xml"
```

---

## Order to Start — API Tests Only (REST Assured against Real API)

```
Terminal 1 → cd banking-api && mvn spring-boot:run
Terminal 2 → change baseURI to http://localhost:8081 in ApiBaseTest.java
Terminal 3 → mvn test "-Dsurefire.suiteXmlFiles=src/test/resources/testng/testng-api.xml"
```

---

## Order to Start — ALL Tests Together (UI + API)

```
Terminal 1 → cd webapp && python -m http.server 3000
             (Selenium needs this)
Terminal 2 → mvn test
             (WireMock auto starts for UI tests)
             (API tests use mock server on 8089)

Note: Make sure port 3000 is running BEFORE mvn test
```
