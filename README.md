# Kata 4 - Javalin Web Service

## Project Overview

This project implements a small web service using Javalin, following the Ports and Adapters architecture.

The service uses Fibonacci as its main domain and exposes HTTP endpoints to calculate Fibonacci sequences and return greeting messages.

The main objective is to practice exposing Java operations through HTTP routes, handling requests, validating input data and returning appropriate HTTP responses.

## Technologies and Dependencies

- **Java:** 26
- **Maven:** Project and dependency management
- **Javalin:** 7.2.4 - HTTP server and routing
- **Gson:** 2.15.0 - JSON serialization

## Project Structure

```text
src/
├── main/
│   └── java/
│       └── software/ulpgc/katas/
│           ├── application/
│           │   ├── domain/
│           │   │   └── FibonacciSeries.java
│           │   ├── ports/
│           │   │   └── SeriesSerializer.java
│           │   ├── usecases/
│           │   │   └── FibonacciCalculationUseCase.java
│           │   └── UseCase.java
│           ├── infrastructure/
│           │   └── adapters/
│           │       ├── endpoints/
│           │       │   ├── FibonacciEndPoint.java
│           │       │   └── HolaEndPoint.java
│           │       ├── EndPoint.java
│           │       └── JsonSeriesSerializer.java
│           └── Main.java
└── test/
```

## Architecture

The project follows the Ports and Adapters architecture, separating the application logic from external infrastructure.

- **Domain:** Contains the Fibonacci calculation logic.
- **Ports:** Defines interfaces for communication with external components.
- **Use Cases:** Implements the application operations.
- **Adapters:** Connects the application with external technologies such as Javalin and Gson.
- **Main:** Configures the server and registers the HTTP routes.

## HTTP API

The server runs on port `8081`.

### GET /hola/{name}

Returns a greeting message using the name provided in the URL.

**Example request:**

```http
GET http://localhost:8081/hola/Victor
```

**Expected response:**

```text
Hola Victor!!!
```

### GET /fibonacci?n={value}

Calculates the first `n` numbers of the Fibonacci sequence and returns the result as JSON.

**Example request:**

```http
GET http://localhost:8081/fibonacci?n=7
```

**Expected response:**

```json
[0,1,1,2,3,5,8]
```

## How to Build and Run

### Requirements

- JDK 26
- Maven

### Compile the project

```bash
mvn clean compile
```

### Run the application

```bash
mvn exec:java -Dexec.mainClass="software.ulpgc.katas.Main"
```

The server will start at:

```text
http://localhost:8081
```

## Verification

The initial implementation was verified by compiling the project successfully using:

```bash
mvn clean compile
```

The compilation completed successfully with `BUILD SUCCESS`.

HTTP endpoint verification and additional input validation tests will be documented as they are implemented.

## Kata Repetitions

The exercise was implemented three times, maintaining the same domain, operations and separation of responsibilities.

- **Iteration 1:** Initial implementation of the web service.
- **Iteration 2:** Reimplementation of the same service to reinforce familiarity with Javalin and the project architecture.
- **Iteration 3:** Third implementation, maintaining the original scope.

Each iteration is documented through separate Git branches and commits.

## Video Explanation

[Watch the explanatory video](https://youtu.be/HMyVz4hCbrc)

