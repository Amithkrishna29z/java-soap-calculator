# SOAP Calculator

This project is a simple SOAP (Simple Object Access Protocol) based calculator application. It demonstrates how to create a SOAP web service using Java and Jakarta XML Web Services (JAX-WS).

The application exposes a calculator service that supports basic arithmetic operations:
- Addition
- Subtraction
- Multiplication
- Division

## Advantages of SOAP

SOAP offers several advantages for enterprise-level web services:

1.  **Language and Platform Independence**: SOAP web services can be written in any language and consumed by any other language (e.g., a Java service can be consumed by a Python client).
2.  **Standardized Protocol**: It uses a formal XML schema (WSDL) to define the service interface, ensuring a strict contract between provider and consumer.
3.  **Built-in Error Handling**: SOAP has a standardized error handling mechanism (SOAP Faults).
4.  **Extensibility**: It supports various extensions (WS-Security, WS-Addressing, etc.) for enterprise requirements like security and reliability.
5.  **Transport Independence**: While typically used over HTTP, SOAP can also be used over other protocols like SMTP or JMS.

## How to Run

### Prerequisites
- Java Development Kit (JDK) 17 or higher
- Maven 3.x

### Steps

1.  **Build the project**:
    ```bash
    mvn clean install
    ```

2.  **Run the application**:
    ```bash
    mvn exec:java
    ```
    This will start the SOAP service at `http://localhost:8080/calculator`.

## Testing with Curl

You can test the SOAP service using `curl` by sending an XML envelope.

**Example: Addition (2 + 3)**

```bash
curl -X POST http://localhost:8080/calculator \
  -H "Content-Type: text/xml; charset=utf-8" \
  -d '<?xml version="1.0" encoding="UTF-8"?>
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:ser="http://service/">
  <soapenv:Header/>
  <soapenv:Body>
    <ser:add>
      <a>2</a>
      <b>3</b>
    </ser:add>
  </soapenv:Body>
</soapenv:Envelope>'
```
