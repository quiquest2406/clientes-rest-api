# Clientes REST API – SOAP Integration

## Description

REST API developed with Java 17 and Spring Boot 4.1.2 that consumes an external SOAP web service using Apache CXF.

The project demonstrates how to expose SOAP operations through REST endpoints, using a WSDL-generated client and externalized configuration.

## Architecture

```text
REST Client / Swagger UI
          |
          | HTTP GET
          v
Spring Boot REST API (Windows)
          |
          | SOAP / HTTP
          v
Apache CXF SOAP Server (Debian)
          |
          v
     Client Data
```

## Technologies

- Java 17
- Spring Boot 4.1.2
- Apache CXF 4.2.0
- Maven
- Springdoc OpenAPI / Swagger UI
- SOAP / WSDL
- REST / JSON
- Git

## Features

- REST endpoint for retrieving client information.
- SOAP client generated from a WSDL.
- Integration between REST and SOAP services.
- External configuration through environment variables.
- Interactive API documentation with Swagger UI.

## Configuration

The SOAP service endpoint is configured using the `SOAP_CLIENTES_ENDPOINT` environment variable.

Example for Windows PowerShell:

```powershell
$env:SOAP_CLIENTES_ENDPOINT="http://localhost:8081/services/clientes"
```

Replace the URL with the address of your SOAP server.

## Build and Run

Requirements:

- JDK 17
- Maven
- An accessible SOAP service compatible with the included WSDL

Compile the application:

```bash
mvn clean compile
```

Start the REST API:

```bash
mvn spring-boot:run
```

The application runs at:

`http://localhost:8080`

## REST Endpoint

### GET /api/clientes/{id}

Example request:

```http
GET http://localhost:8080/api/clientes/1001
```

Example response:

```json
{
  "id": 1001,
  "resultado": "Cliente encontrado: ID 1001 - Nombre: Juan Pérez"
}
```

The response depends on the connected SOAP service.

## Swagger UI

Once the application is running, open:

`http://localhost:8080/swagger-ui.html`

Swagger UI allows developers to explore and test the REST endpoints directly from a browser.

## Project Structure

```text
clientes-rest-api/
├── src/
│   └── main/
│       ├── java/
│       │   └── cl/quique/
│       │       ├── clientes_rest_api/
│       │       └── rest/
│       │           ├── client/
│       │           └── controller/
│       └── resources/
│           ├── application.properties
│           └── wsdl/
│               └── clientes.wsdl
├── pom.xml
├── .gitignore
└── README.md
```

## Notes

This project is intended for learning, technical demonstrations, and backend integration practice.

The SOAP server is a separate application and must be running for successful end-to-end requests.