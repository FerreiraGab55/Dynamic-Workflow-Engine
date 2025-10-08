# 🧠 Dynamic Workflow Engine

[![Build](https://img.shields.io/github/actions/workflow/status/FerreiraGab55/dynamic-workflow-engine/maven.yml?branch=main)](https://github.com/FerreiraGab55/dynamic-workflow-engine/actions)
[![Java](https://img.shields.io/badge/java-17-brightgreen)](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)
[![License](https://img.shields.io/badge/license-MIT-blue)](LICENSE)

A modular backend project built with **Java 17** and **Spring Boot 3.5.6**, designed to explore architecture, design patterns, and reflective programming in a real-world context.  
This repository represents both a **learning journey** and a **professional portfolio project** focused on clean, extensible backend design.

---

## 🚀 Project Overview

The **Dynamic Workflow Engine** simulates how workflow automation platforms (like **Camunda**, **Temporal**, or **Flowable**) orchestrate business logic.  
Unlike those tools, this engine is intentionally simplified and built for **didactic purposes** — to study how **factories, handlers, reflection, and modular architecture** interact inside a real backend system.

The engine will be capable of dynamically executing a sequence of **workflow steps** defined at runtime, using JSON-based configurations or database definitions.  
These stages reflect **incremental development and learning milestones**, allowing the system to grow from a simple engine to a modular, production-like architecture.

---

## 🧩 Core Learning Objectives

- Understand how to **design modular, extensible backends**.
- Apply **GoF design patterns** in a meaningful, production-like context.
- Use **Spring Boot’s dependency injection** to compose runtime behavior.
- Explore **Reflection** safely for dynamic workflow discovery.
- Learn how to structure code following **clean architecture** principles.

---

## 🏗️ Architecture Overview

The project follows a **modular layered architecture**, balancing clean design and flexibility.


com.gabrielferreira.workflowengine
│
├── application/ → REST controllers and service orchestration
│ └── controller/ → API endpoints (workflow execution, management)
│
├── core/ → Engine core: factories, handlers, models
│ ├── engine/ → WorkflowEngine, WorkflowExecutor, WorkflowContext
│ ├── factory/ → WorkflowFactory and registration logic
│ ├── handler/ → Step handlers, Chain of Responsibility logic
│ ├── model/ → WorkflowDefinition, StepDefinition, etc.
│ └── annotation/ → Custom annotations like @WorkflowStep
│
├── domain/ → Concrete workflow implementations and DTOs
│ ├── steps/ → Example steps like ValidateData, SendEmail
│ └── dto/ → Domain data models
│
├── config/ → Spring configuration and bean setup
│
└── util/ → Utilities (JSON mappers, Reflection helpers)
---

## ⚙️ Tech Stack

| Technology | Version | Purpose |
|-------------|---------|----------|
| **Java** | 17      | LTS version, stable and modern |
| **Spring Boot** | 3.5.6   | Framework backbone (IoC, REST, configuration) |
| **Maven** | —       | Dependency and build management |
| **Jackson** | —       | JSON serialization and mapping |
| **Lombok** | —       | Boilerplate reduction (DTOs and models) |
| **H2 Database** | —       | Lightweight in-memory persistence (for workflow definitions) |
| **JUnit 5** | —       | Unit testing and handler validation |

---

## 🧠 Design Patterns (Planned and Implemented)

| Pattern | Purpose |
|----------|----------|
| **Factory Method** | Creates workflow instances dynamically |
| **Chain of Responsibility** | Defines and executes sequential workflow steps |
| **Strategy** | Encapsulates execution behavior for each workflow type |
| **Template Method** | Provides base execution skeleton for steps |
| **Builder (future)** | Constructs workflow definitions programmatically |
| **Singleton (Spring Beans)** | Ensures single instance for the core engine |

---

## 🔍 Dependency Setup (Maven)

Project dependencies are defined in `pom.xml`.  
Key libraries include:

- `spring-boot-starter-web`
- `spring-boot-starter-data-jpa`
- `jackson-databind`
- `lombok`
- `h2database`
- `spring-boot-starter-test`

All dependencies are fully **Java 17** and **Spring Boot 3.3.3** compatible.

---

## 🧭 Development Roadmap

| Stage | Description | Status |
|--------|--------------|--------|
| **1. Project Setup** | Initialize project and architecture | ✅ Done |
| **2. Core Engine Design** | Define core entities (`WorkflowEngine`, `WorkflowStep`, `WorkflowFactory`) | 🔄 In progress |
| **3. Reflection & Discovery** | Implement annotation-based step registration | ⏳ Pending |
| **4. JSON Integration** | Allow workflows to be defined and executed dynamically | ⏳ Pending |
| **5. Persistence** | Store workflow definitions and logs using JPA/H2 | ⏳ Pending |
| **6. REST Layer** | Expose API endpoints for workflow management | ⏳ Pending |
| **7. Testing & Documentation** | Unit tests + extended README | ⏳ Pending |

---

## 🧰 How to Run

```bash
# Clone repository
git clone https://github.com/FerreiraGab55/dynamic-workflow-engine.git
cd dynamic-workflow-engine

# Run via Maven
mvn spring-boot:run

Then open:
➡️ http://localhost:8080/
```

---

## 🧭 Next Steps

- [ ] Define the **core class structure (Factory + Chain + Models)**  
- [ ] Implement the **`WorkflowEngine`** service  
- [ ] Create the **annotation scanning mechanism** for `@WorkflowStep`  
- [ ] Integrate **Spring dependency injection** with dynamic class discovery  

---