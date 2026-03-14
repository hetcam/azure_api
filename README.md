# Azure API

A minimal Spring Boot REST API that exposes a single endpoint returning **"Hello Azure World"**.

## Requirements

- **Java 21**
- **Maven 3.6+**

## Build

```bash
mvn clean package
```

## Run

```bash
mvn spring-boot:run
```

Or run the packaged JAR:

```bash
java -jar target/azure-api-1.0.0-SNAPSHOT.jar
```

## API

| Method | Endpoint           | Description                    |
|--------|--------------------|--------------------------------|
| GET    | `/api/azure/hello` | Returns the string `Hello Azure World` |

**Example**

```bash
curl http://localhost:8080/api/azure/hello
```

Response: `Hello Azure World`

## Tests

```bash
mvn test
```

## Project structure

```
src/main/java/com/azure/api/
├── AzureApiApplication.java      # Spring Boot entry point
└── controller/
    └── AzureController.java     # REST controller with /api/azure/hello
```
