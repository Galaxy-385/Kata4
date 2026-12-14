# Kata 4 - Javalin Web Service

## Project Overview

This project implements a small HTTP web service in Java using Javalin. It follows the Ports and Adapters architecture to separate the application logic from HTTP and JSON infrastructure.

The service exposes two operations:

- A greeting endpoint that receives a name through a path parameter.
- A Fibonacci endpoint that receives the number of terms through a query parameter and returns the sequence as JSON.

The exercise focuses on HTTP routing, request parameters, JSON serialization, input validation, and appropriate HTTP response codes.

## Technologies and Dependencies

- **Java:** 27
- **Maven:** Project and dependency management
- **Javalin:** 7.2.4 - HTTP server and routing
- **Gson:** 2.15.0 - JSON serialization

## Project Structure

```text
Kata4/
├── pom.xml
├── README.md
└── src/
    └── main/
        └── java/
            └── software/ulpgc/katas/
                ├── application/
                │   ├── domain/
                │   │   └── FibonacciSeries.java
                │   ├── ports/
                │   │   └── SeriesSerializer.java
                │   ├── usecases/
                │   │   └── FibonacciCalculationUseCase.java
                │   └── UseCase.java
                ├── infrastructure/
                │   └── adapters/
                │       ├── endpoints/
                │       │   ├── FibonacciEndPoint.java
                │       │   └── HolaEndPoint.java
                │       ├── EndPoint.java
                │       └── JsonSeriesSerializer.java
                └── Main.java
```

## Architecture

The project uses the Ports and Adapters architecture:

- **Domain:** `FibonacciSeries` calculates the Fibonacci sequence using `long` values.
- **Ports:** `SeriesSerializer` defines the contract for serializing a Fibonacci sequence.
- **Use Cases:** `FibonacciCalculationUseCase` coordinates the calculation and serialization.
- **Infrastructure Adapters:** `FibonacciEndPoint` and `HolaEndPoint` handle HTTP requests. `JsonSeriesSerializer` converts the sequence into JSON using Gson.
- **Application Interface:** `UseCase` defines the execution contract used by the endpoint.
- **Main:** Starts the Javalin server and registers the HTTP routes.

This separation keeps the Fibonacci calculation independent of Javalin and Gson.

## HTTP API

The server listens on port `8081`.

### GET /hola/{name}

Returns a greeting using the name supplied as a path parameter.

**Example request:**

```http
GET http://localhost:8081/hola/Victor
```

**Response:**

```text
Hola Victor!!!
```

### GET /fibonacci?n={value}

Calculates the first `n` terms of the Fibonacci sequence and returns them as a JSON array.

The query parameter `n` is required and must be an integer between **0 and 92**, inclusive. The implementation uses Java's `long` type to avoid the integer overflow that occurs with `int` for larger Fibonacci values.

**Successful request:**

```http
GET http://localhost:8081/fibonacci?n=7
```

**Response (200 OK):**

```json
[0,1,1,2,3,5,8]
```

**Validation and error responses:**

| Request | Expected response |
|---|---|
| `/fibonacci?n=10` | `200 OK` |
| `/fibonacci?n=0` | `200 OK` with an empty JSON array |
| `/fibonacci?n=92` | `200 OK` |
| `/fibonacci` | `400 Bad Request` - missing parameter |
| `/fibonacci?n=abc` | `400 Bad Request` - parameter is not an integer |
| `/fibonacci?n=-1` | `400 Bad Request` - value is outside the allowed range |
| `/fibonacci?n=93` | `400 Bad Request` - value is outside the allowed range |

Invalid requests receive a descriptive error message. Valid Fibonacci responses use the `application/json` content type.

## Build and Run

### Requirements

- JDK 27
- Maven

### Compile the project

Run the following command from the project root:

```bash
mvn clean compile
```

### Run the application from IntelliJ IDEA

1. Open the project as a Maven project.
2. Wait for Maven to load the dependencies.
3. Open `src/main/java/software/ulpgc/katas/Main.java`.
4. Run the `main` method.
5. The server will start at `http://localhost:8081`.

## Manual API Verification

With the server running, use the following commands to check successful requests:

```bash
curl -i "http://localhost:8081/hola/Victor"
curl -i "http://localhost:8081/fibonacci?n=7"
curl -i "http://localhost:8081/fibonacci?n=0"
curl -i "http://localhost:8081/fibonacci?n=50"
curl -i "http://localhost:8081/fibonacci?n=92"
```

Check invalid input handling with:

```bash
curl -i "http://localhost:8081/fibonacci"
curl -i "http://localhost:8081/fibonacci?n=abc"
curl -i "http://localhost:8081/fibonacci?n=-1"
curl -i "http://localhost:8081/fibonacci?n=93"
curl -i "http://localhost:8081/fibonacci?n=100000000"
```


The valid Fibonacci requests should return `200 OK`; invalid requests should return `400 Bad Request`.

## Kata Repetitions

The kata was implemented in three iterations, keeping the same domain and functional scope:

- **Iteration 1:** `master`
- **Iteration 2:** `iteration2`
- **Iteration 3:** `iteration3`

Each iteration is represented by its own Git branch and commits.

## Video Explanation

[Watch the explanatory video](https://youtu.be/HMyVz4hCbrc)
