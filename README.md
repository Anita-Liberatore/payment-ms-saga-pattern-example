# Payment Microservice

## Overview
The **Payment Microservice** is a Spring Boot application designed to handle payment processing within a distributed system. It communicates with other microservices via Apache Kafka, leveraging Spring Cloud Stream for event-driven messaging.

## Features
- **Payment Processing**: Authorizes or rejects payments based on predefined business rules.
- **Event-Driven Architecture**: Uses Kafka topics to read and write payment-related events.
- **Dockerized Environment**: Runs seamlessly with Docker Compose for local development.
- **Spring Boot**: Simplifies application development with embedded Tomcat and production-ready features.

## Prerequisites
- **Java 17** or higher
- **Maven** (for dependency management)
- **Docker** and **Docker Compose** (for running Kafka and Zookeeper)
- **Kafka** (via Docker Compose)

## Getting Started

### 1. Clone the Repository
```bash
git clone <repository-url>
cd payment-ms
