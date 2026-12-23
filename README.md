# Order Management

[![Build and test](https://github.com/Sawarni/java-order-management/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/Sawarni/java-order-management/actions/workflows/ci.yml)

A Spring Boot service for managing products, product categories, and inventory. Creating a product publishes an event that initializes its inventory.

## Technology

- Java 25
- Spring Boot
- Spring Data JPA
- PostgreSQL for the application database
- Maven Wrapper

## Getting started

### Prerequisites

- JDK 25
- PostgreSQL

### Run locally

1. Create a PostgreSQL database for the service.
2. Configure the datasource URL, username, and password for your environment. Do not commit credentials; use environment variables or an external configuration source.
3. Start the application:

   ```shell
   ./mvnw spring-boot:run
   ```

   On Windows, run `mvnw.cmd spring-boot:run`.

The service listens on port `8080` by default.

## API overview

| Method | Path | Description |
| --- | --- | --- |
| `POST` | `/products` | Create a product |
| `GET` | `/products` | List products |
| `GET` | `/products/{id}` | Get a product |
| `GET` | `/inventory` | List inventory |
| `GET` | `/inventory/{productId}` | Get inventory for a product |
| `POST` | `/inventory` | Add inventory |
| `PUT` | `/inventory/{productId}/reserve/{quantity}` | Reserve inventory |
| `PUT` | `/inventory/{productId}/release/{quantity}` | Release reserved inventory |

Interactive API documentation is available at `/swagger-ui/index.html` when the service is running.

## Build and test

Run the full Maven verification, including tests:

```shell
./mvnw --batch-mode verify
```

On Windows, run `mvnw.cmd --batch-mode verify`.

Tests use an in-memory H2 database configured in `src/test/resources/application.yaml`; PostgreSQL is not required for the test suite.

## Continuous integration

GitHub Actions runs the Maven verification with Java 25 on pushes to `main`, pull requests targeting `main`, and manual workflow dispatches. See [`.github/workflows/ci.yml`](.github/workflows/ci.yml).
