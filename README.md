# First Java CRUD – REST API

**Student ID:** 79792

Spring Boot + Vaadin CRUD app for customers (H2 in-memory DB). The Vaadin UI and the REST API use the same `CustomerRepository`, so they share data.

## Run

Requirements: JDK 21.

```
cd initial
./mvnw spring-boot:run        # Windows: mvnw.cmd spring-boot:run
```

- UI: http://localhost:8080/
- API: http://localhost:8080/api/customers

## Endpoints

| Method | Endpoint | Description | Status codes |
|---|---|---|---|
| GET | /api/customers | All customers | 200 |
| GET | /api/customers?name=John | Filter by first/last name | 200 |
| GET | /api/customers/{id} | Customer by ID | 200, 404 |
| POST | /api/customers | Create customer | 201, 400 |
| PUT | /api/customers/{id} | Update customer | 200, 400, 404 |
| DELETE | /api/customers/{id} | Delete customer | 204, 404 |
| GET | /api/info | App info | 200 |
| GET | /api/customers/statistics | Total customers + contributor ID | 200 |

Customer JSON:
```json
{ "id": 1, "firstName": "Jack", "lastName": "Bauer", "email": "jack.bauer@example.com" }
```

## Example requests

```
curl http://localhost:8080/api/customers
curl http://localhost:8080/api/customers/1
curl "http://localhost:8080/api/customers?name=Kim"
curl -X POST http://localhost:8080/api/customers -H "Content-Type: application/json" -d "{\"firstName\":\"John\",\"lastName\":\"Smith\",\"email\":\"john@example.com\"}"
curl -X PUT http://localhost:8080/api/customers/1 -H "Content-Type: application/json" -d "{\"firstName\":\"Jack\",\"lastName\":\"Bauer\",\"email\":\"jack.new@example.com\"}"
curl -X DELETE http://localhost:8080/api/customers/2
curl http://localhost:8080/api/info
```

All requests are also in [requests.http](requests.http).

## Screenshots

See the [doc](doc/) folder.

## Pull Requests

- Statistics endpoint in my repo (by partner): https://github.com/79792/First-Java-CRUD-REST/pull/1
- Statistics endpoint in partner's repo (by me): https://github.com/PARTNER/First-Java-CRUD-REST/pull/1
