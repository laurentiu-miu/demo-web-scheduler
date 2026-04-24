# Distributed Scheduler Demo (Request → Items → Analytics)
OpenAPI, Distributed Scheduler, JPA, Web, Spring Boot

## 📌 Overview

This project demonstrates a distributed, database-driven scheduler
system built with Spring Boot, PostgreSQL, JPA, Liquibase, and UUID v7.

It implements a multi-stage processing pipeline:

Request → Item Generation → Analytics

Each stage is processed asynchronously using schedulers and database row
locking (FOR UPDATE SKIP LOCKED).

------------------------------------------------------------------------

## 🧠 Functional Flow

### 1. Create Request

POST /api/v1/requests

Payload: { "min": 10, "max": 13 }

Creates: - request entity - request_status = REQUEST_CREATED

------------------------------------------------------------------------

### 2. Item Generation Scheduler

-   Runs periodically
-   Picks requests with REQUEST_CREATED
-   Locks rows using FOR UPDATE SKIP LOCKED
-   Generates items in range \[min, max\]
-   Each item takes configurable time (e.g. 2 seconds)
-   Marks request as ITEMS_GENERATED

------------------------------------------------------------------------

### 3. Analytics Scheduler

-   Picks requests with ITEMS_GENERATED
-   Locks rows
-   Reads items
-   Computes sum(value)
-   Stores analytics
-   Marks request as ANALYTICS_CREATED

------------------------------------------------------------------------

## 🧱 Data Model

Request: - id (UUID v7) - min - max

Request Status (append-only): - id - request_id - status

Item: - id (UUID v7) - request_id - value

Analytics: - id (UUID v7) - request_id - result - processed_item_ids

------------------------------------------------------------------------

## 🔁 Scheduler Behavior

Schedulers process continuously in batches:

while (there is work): take batch process batch

Configurable via:

pipeline: scheduler: batch-size: 10 fixed-delay-ms: 5000 item-delay-ms:
2000

------------------------------------------------------------------------

## 🔒 Concurrency Model

Uses: SELECT ... FOR UPDATE SKIP LOCKED

Guarantees: - parallel execution - no duplicate processing - safe
distributed locking

Transaction is kept open during processing: BEGIN → SELECT → PROCESS →
COMMIT

------------------------------------------------------------------------

## ⚙️ Distributed Scheduler Concept

Instead of: Scheduler decides work

We use: Database decides ownership

Multiple instances: - each locks different rows - no coordination needed

------------------------------------------------------------------------

## 🎥 Key Principles

1.  Work stored in DB
2.  Workers pull work
3.  Lock = ownership
4.  Stateless workers
5.  Horizontal scaling

------------------------------------------------------------------------

## ⚠️ Trade-offs

Current demo: - long transactions - DB locks during processing

Production: - async processing - event-driven - retry mechanisms

------------------------------------------------------------------------

## 🚀 Summary

-   database-driven scheduling
-   safe parallel processing
-   distributed coordination

FOR UPDATE SKIP LOCKED = powerful distributed scheduler
