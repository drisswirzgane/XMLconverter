# XML / JSON / YAML Converter

Project made for the module **Data Exchange and Interoperability**, taught by **Mr. El Habib Nfaoui**.

Made by: **Wirzgane Driss**

## Description
A Spring Boot application that converts data between XML, JSON and YAML, with a REST API and a web client.

## Technologies
Java 17, Spring Boot, Jackson

## Structure
- `ConverterController.java`: receives a file or text and returns the result
- `ConverterService.java`: does the conversion
- `static/index.html`: web client

## Run
Requires Java 17+ and Maven.

    mvn spring-boot:run

Then open http://localhost:8080

## API
`POST /api/convert` (form-data)

| Field | Value |
|---|---|
| `file` or `text` | the input |
| `from` | `json`, `xml` or `yaml` |
| `to` | `json`, `xml` or `yaml` |

Example:

    curl localhost:8080/api/convert -F "from=json" -F "to=yaml" -F 'text={"name":"Sara","age":20}'
