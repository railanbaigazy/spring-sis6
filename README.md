# SIS 6 - Kafka with Spring Boot

## Overview

This project is a Kafka-powered starter for a social media backend built with Spring Boot 3, PostgreSQL, Flyway, and
Swagger/OpenAPI.

It contains:

- Post module
- Feed module
- Notification consumer

## How to run this project

### 1. Start PostgreSQL

```bash
docker run -d --name postgres \
 -p 5432:5432 \
 -e POSTGRES_DB=social_db \
 -e POSTGRES_USER=postgres \
 -e POSTGRES_PASSWORD=postgres \
 postgres:15
```

### 2. Start Kafka in KRaft mode

```bash
docker run -d --name kafka \
 -p 9092:9092 \
 -e KAFKA_NODE_ID=1 \
 -e KAFKA_PROCESS_ROLES=broker,controller \
 -e KAFKA_CONTROLLER_QUORUM_VOTERS=1@localhost:9093 \
 -e KAFKA_LISTENERS=PLAINTEXT://0.0.0.0:9092,CONTROLLER://0.
0.0.0:9093 \
 -e KAFKA_ADVERTISED_LISTENERS=PLAINTEXT://localhost:9092 \
 -e KAFKA_LISTENER_SECURITY_PROTOCOL_MAP=PLAINTEXT:PLAINTEX
T,CONTROLLER:PLAINTEXT \
 -e KAFKA_CONTROLLER_LISTENER_NAMES=CONTROLLER \
 -e KAFKA_OFFSETS_TOPIC_REPLICATION_FACTOR=1 \
 -e CLUSTER_ID=Mk3OEYBSD34fcwNTJENDLw \
 confluentinc/cp-kaf
```

### 3. Start the application

```bash
mvn clean spring-boot:run
```

### 4. Access Swagger UI

Open your browser and go to:
http://localhost:8080/swagger-ui/index.html

## Endpoints

