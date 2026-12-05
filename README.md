# Jakarta EE Game & Tournament Hub

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?logo=openjdk&logoColor=white)
![Jakarta EE](https://img.shields.io/badge/Jakarta%20EE-Enterprise-F89820)
![PrimeFaces](https://img.shields.io/badge/PrimeFaces-12.0-007ACC)
![Maven](https://img.shields.io/badge/Maven-WAR-C71A36?logo=apachemaven&logoColor=white)

A multi-tier **Jakarta EE** enterprise web application for managing video games, publishers, players, and esports tournaments. Built with **Jakarta Faces (JSF) & PrimeFaces**, **Jakarta Persistence (JPA)**, **Jakarta RESTful Web Services (JAX-RS)**, and **Jakarta Messaging (JMS)** for asynchronous tournament registration processing.

---

## Architecture & Key Features

* **Presentation Layer (`jsf/`, `webapp/`):** Interactive UI built with **Jakarta Faces (JSF)**, **PrimeFaces 12**, and Facelets templating (`WEB-INF/template/template.xhtml`) supporting full CRUD operations, game search (`SearchGame.xhtml`), and tournament management.
* **Persistence Layer (`vao/`, `dao/`):** Relational data modeling (`Game`, `Publisher`, `Person`, `Tournament`) managed via **JPA** (`META-INF/persistence.xml`) and a clean DAO abstraction (`GameDao`, `PersonDao`, `TournamentDao`).
* **RESTful API & Client (`rest/`, `client/`):** Exposes game resources via **JAX-RS** (`RestApplication`, `GameResource`) alongside a dedicated REST client (`GameRestClient`) for programmatic consumption.
* **Asynchronous Messaging (`jms/`):** Decouples tournament registration workflows using **JMS** with a message producer (`TournamentRegistrationProducer`) and a **Message-Driven Bean** (`TournamentRegistrationMDB`).

---

## Project Structure

```text
jakarta-game-tournament-hub/
├── pom.xml                                      # Maven build & Jakarta EE / PrimeFaces dependencies
└── src/main/
    ├── java/sample/
    │   ├── vao/                                 # JPA entities (Game, Publisher, Person, Tournament)
    │   ├── dao/                                 # Data Access Objects & interfaces
    │   ├── jsf/                                 # CDI / JSF backing beans
    │   ├── rest/                                # JAX-RS application & REST endpoints
    │   ├── client/                              # JAX-RS REST client
    │   └── jms/                                 # JMS producer & Message-Driven Bean (MDB)
    ├── resources/META-INF/
    │   └── persistence.xml                      # JPA persistence unit configuration
    └── webapp/
        ├── WEB-INF/                             # beans.xml, faces-config.xml, Facelets template
        ├── gameWindows/                         # Add/Edit/Detail XHTML views
        └── *.xhtml                              # Main views (games, people, tournaments, search)
```

---

## Build & Deployment

### Prerequisites
* **JDK 17+**
* **Apache Maven 3.8+**
* **Jakarta EE Application Server** (e.g., **WildFly** with JMS/ActiveMQ Artemis enabled and a configured datasource matching `persistence.xml`)

### Steps
1. Clone the repository:
   ```bash
   git clone [https://github.com/mahmuterensrc/jakarta-game-tournament-hub.git](https://github.com/mahmuterensrc/jakarta-game-tournament-hub.git)
   cd jakarta-game-tournament-hub
   ```
2. Build the `.war` artifact:
   ```bash
   mvn clean package
   ```
3. Deploy the generated `target/*.war` file to your WildFly `standalone/deployments/` directory (using the `standalone-full.xml` profile for JMS support) and open the application in your browser.