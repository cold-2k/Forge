# Forge

**A Java-based Concurrent Transaction Processing Engine**

Forge is a personal project focused on building a transaction processing engine that manages operations on shared in-memory data.

The goal is to explore how transaction systems maintain data consistency, handle concurrent operations, detect conflicts, and ensure reliable state changes under competing workloads.

## Motivation

When multiple transactions operate on the same data, problems such as race conditions, lost updates, and inconsistent state can occur.

Forge explores the engineering principles behind reliable transaction processing by implementing these mechanisms from the ground up in Java.

## Core Concepts

- **Transactions:** Represent a sequence of operations performed against shared data.
- **Storage:** Provide a centralized in-memory key-value storage layer.
- **Commit & Rollback:** Manage transaction changes and their lifecycle.
- **Atomicity:** Ensure transaction changes are applied consistently.
- **Concurrency Control:** Coordinate simultaneous operations on shared data.
- **Conflict Detection:** Identify conflicting transactions and prevent inconsistent updates.

## Tech Stack

- Java
- Maven
- JUnit 5

## Project Structure

```text
forge/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── ...
│   └── test/
│       └── java/
│           └── ...
├── pom.xml
└── README.md
```

## Development Roadmap

- [x] In-memory storage abstraction
- [x] Transaction abstraction
- [ ] Transaction lifecycle and state management
- [ ] Atomic commit mechanism
- [ ] Concurrency control
- [ ] Transaction conflict detection
- [ ] Concurrent transaction testing
- [ ] Failure handling and recovery

*Roadmap items should be updated as implementation progresses.*

## Running Tests

Run the test suite using Maven:

```bash
mvn test
```

## Project Goals

Forge is an exploration of the fundamentals behind transaction processing systems, with an emphasis on:

- Correctness over premature optimization
- Explicit transaction lifecycle management
- Safe concurrent access to shared state
- Test-driven development
- Understanding the internals of reliable backend systems

---

**Status:** Work in Progress
