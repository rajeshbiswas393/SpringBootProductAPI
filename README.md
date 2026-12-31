# Asynchronous Order Processing Pipeline Using Spring Boot & Apache Kafka

## Project Overview

This project demonstrates an asynchronous, event-driven order-processing architecture built using **Java, Spring Boot, Apache Kafka, and Docker**.

The application implements an end-to-end order-processing pipeline where multiple independent services communicate asynchronously through Apache Kafka.

The primary objective is to demonstrate how distributed services can process business transactions independently while maintaining end-to-end idempotency using a unique key (`uniqueKey`).

The architecture helps reduce service coupling, improves scalability, and supports reliable asynchronous communication between microservices.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend programming language |
| Spring Boot | Application framework |
| Spring Kafka | Kafka integration |
| Apache Kafka | Asynchronous messaging |
| Docker | Running Kafka container |
| MySQL | Relational database |
| Maven | Dependency management |
| REST API | Initial order request |

## System Architecture

The application follows an event-driven architecture.

### Processing Flow

```text
                 Client Request
                       |
                       v
                  OrderService
                       |
                       v
                Kafka: Inventory
                       |
                       v
                InventoryService
                       |
                       v
                 Kafka: Payment
                       |
                       v
                 PaymentService
                       |
                       v
              Kafka: Notification
                       |
                       v
              NotificationService
                       |
                       v
                Order Completed
```

### Service Responsibilities

#### 1. OrderService
- Receives order requests through a REST API.
- Generates or accepts a unique key (`uniqueKey`) for identifying the business transaction.
- Publishes the order event to the Inventory Kafka topic.
- Initiates the asynchronous processing pipeline.

#### 2. InventoryService
- Consumes order events from the Inventory topic.
- Validates the order and checks product availability.
- Uses the unique key to prevent duplicate processing.
- Publishes the processed order to the Payment topic.

#### 3. PaymentService
- Consumes order events from the Payment topic.
- Processes payment-related operations.
- Uses the unique key to identify previously processed transactions.
- Publishes payment results to the Notification topic.

#### 4. NotificationService
- Consumes payment events from the Notification topic.
- Handles customer notification operations, such as order confirmation.
- Uses the unique key to avoid duplicate notification processing.

## End-to-End Idempotency

One of the important features of this project is maintaining end-to-end idempotency across multiple asynchronous processing stages.

### What is Idempotency?

Idempotency ensures that processing the same business request multiple times does not result in unintended duplicate business operations.

For example, if a client submits an order and the same request is received multiple times due to network retries, the application should avoid:
- Creating duplicate orders.
- Reserving inventory multiple times.
- Charging the customer multiple times.
- Sending duplicate order confirmation notifications.

### Unique Key Implementation

A unique key (`uniqueKey`) is used to identify an individual business transaction throughout the entire processing pipeline.

The same key is propagated across all services:

```text
OrderService
     |
     | uniqueKey
     v
InventoryService
     |
     | uniqueKey
     v
PaymentService
     |
     | uniqueKey
     v
NotificationService
```

Each service checks whether the incoming transaction has already been processed before performing its business operation.

Conceptually:

```java
if (isAlreadyProcessed(uniqueKey)) {
    return;
}

// Execute business operation

saveProcessedUniqueKey(uniqueKey);
```

**Important:** For production-grade idempotency, the processed key should be persisted with a database-level unique constraint. The idempotency record and corresponding business operation should be committed atomically. Merely checking a key before processing is vulnerable to concurrent duplicate requests and application crashes.

## Asynchronous Communication with Apache Kafka

Apache Kafka acts as the messaging backbone of the application.

Instead of directly invoking one service from another, each service publishes messages to Kafka topics.

Benefits:
- Loose coupling between services.
- Independent service scaling.
- Asynchronous processing.
- Better resilience against temporary service unavailability.
- Independent message consumption and offset management.

### Kafka Topics

| Kafka Topic | Producer | Consumer |
|---|---|---|
| Inventory Topic | OrderService | InventoryService |
| Payment Topic | InventoryService | PaymentService |
| Notification Topic | PaymentService | NotificationService |

## Running Kafka Using Docker

Kafka runs inside a Docker container, allowing the messaging infrastructure to be started independently of the Spring Boot application.

Make sure Docker is running before starting the application.

Example Docker Compose configuration (single-node Kafka in KRaft mode):

```yaml
services:
  kafka:
    image: apache/kafka:3.8.1
    container_name: kafka
    ports:
      - "9092:9092"
    environment:
      KAFKA_NODE_ID: 1
      KAFKA_PROCESS_ROLES: broker,controller
      KAFKA_LISTENERS: PLAINTEXT://:9092,CONTROLLER://:9093
      KAFKA_ADVERTISED_LISTENERS: PLAINTEXT://localhost:9092
      KAFKA_CONTROLLER_LISTENER_NAMES: CONTROLLER
      KAFKA_CONTROLLER_QUORUM_VOTERS: 1@localhost:9093
      KAFKA_LISTENER_SECURITY_PROTOCOL_MAP: CONTROLLER:PLAINTEXT,PLAINTEXT:PLAINTEXT
      KAFKA_INTER_BROKER_LISTENER_NAME: PLAINTEXT
      KAFKA_OFFSETS_TOPIC_REPLICATION_FACTOR: 1
```

Start Kafka:

```bash
docker compose up -d
```

Check the container:

```bash
docker ps
```

Stop Kafka:

```bash
docker compose down
```

## Spring Boot Kafka Configuration

Producer configuration:

```properties
spring.kafka.bootstrap-servers=localhost:9092

spring.kafka.producer.key-serializer=org.apache.kafka.common.serialization.StringSerializer

spring.kafka.producer.value-serializer=org.springframework.kafka.support.serializer.JsonSerializer
```

Consumer configuration:

```properties
spring.kafka.consumer.group-id=local-test-group

spring.kafka.consumer.auto-offset-reset=earliest

spring.kafka.consumer.key-deserializer=org.apache.kafka.common.serialization.StringDeserializer

spring.kafka.consumer.value-deserializer=org.springframework.kafka.support.serializer.JsonDeserializer

spring.kafka.consumer.properties.spring.json.trusted.packages=*
```

## Example Order Processing

An example order request:

```json
{
  "uniqueKey": "ORDER-2026-0001",
  "orderId": 1001,
  "productName": "Laptop",
  "quantity": 1
}
```

The request is submitted to the OrderService REST API.

The OrderService publishes the request to Kafka, and the remaining services process it asynchronously.

The same `uniqueKey` is maintained throughout the pipeline to identify duplicate transactions.

## Key Features

- Asynchronous order processing using Apache Kafka.
- Event-driven communication between independent Spring Boot services.
- Docker-based Kafka infrastructure.
- JSON serialization and deserialization using Spring Kafka.
- End-to-end transaction identification using a unique key.
- Idempotency checks across Inventory, Payment, and Notification services.
- Reduced coupling between business services.
- Scalable service-oriented processing architecture.

## Reliability and Production Considerations

The current implementation demonstrates the core asynchronous processing and idempotency concepts.

Further production-grade improvements can include:

1. **Transactional Outbox Pattern:** Ensure database updates and event publication are coordinated reliably.
2. **Dead Letter Topics (DLT):** Isolate messages that repeatedly fail processing.
3. **Retry Mechanism:** Handle temporary failures without losing messages.
4. **Database-Level Unique Constraints:** Prevent concurrent duplicate processing.
5. **Kafka Consumer Offset Management:** Coordinate message acknowledgement with successful business processing.
6. **Saga Pattern:** Manage distributed business transactions and compensating actions, especially when payment or inventory operations fail.
7. **Observability:** Introduce structured logging, correlation IDs, metrics, and distributed tracing.
8. **Schema Evolution:** Use a schema management strategy to maintain compatibility between producers and consumers.

## Learning Objectives

This project demonstrates practical implementation of:

- Apache Kafka producer and consumer.
- Spring Boot asynchronous processing.
- Event-driven microservice communication.
- JSON-based Kafka messaging.
- Distributed transaction challenges.
- Idempotency in distributed systems.
- Docker-based infrastructure management.
- Reliable asynchronous workflow design.

## Conclusion

This project demonstrates how Apache Kafka can be integrated with Spring Boot to build an asynchronous, event-driven order-processing pipeline.

By propagating a unique transaction key across OrderService, InventoryService, PaymentService, and NotificationService, the application demonstrates an approach to preventing duplicate business operations across distributed processing stages.

The project provides a practical foundation for understanding Kafka-based microservice communication, idempotency, and distributed system reliability.
