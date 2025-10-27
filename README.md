# spring-tp-couplage

A minimal Spring Boot REST API demonstrating loose coupling with a simple in‑memory service. It exposes CRUD endpoints to manage Produit (Product) resources and a search endpoint. This project is suitable for learning and small demos.

## Overview
- Stack: Java 17, Spring Boot 3.5.6, Gradle (with Wrapper)
- Entry point: `com.tp.SpringTpCouplageApplication`
- REST endpoints under `/api/produits` (see API section)
- Storage: in‑memory list (no database)

## Requirements
- Java Development Kit (JDK) 17 or newer
- Git (to clone the repo)
- No global Gradle installation required; project uses the Gradle Wrapper (`gradlew`/`gradlew.bat`)
- Optional: An IDE like IntelliJ IDEA or Eclipse

## Setup
1. Clone the repository
   - Windows PowerShell:
     - `git clone <your-repo-url>`
     - `cd spring-tp-couplage`
   - macOS/Linux:
     - `git clone <your-repo-url>`
     - `cd spring-tp-couplage`
2. Ensure JDK 17 is available (the build config uses a Java 17 toolchain)

## Run the application
- Using Gradle Wrapper (recommended):
  - Windows: `./gradlew.bat bootRun`
  - macOS/Linux: `./gradlew bootRun`
- Build an executable JAR and run:
  - Build: 
    - Windows: `./gradlew.bat clean build`
    - macOS/Linux: `./gradlew clean build`
  - Run:
    - `java -jar build/libs/spring-tp-couplage-0.0.1-SNAPSHOT.jar`

By default, Spring Boot runs on port 8080. You can change the port via environment variable or property (see Environment section).

## API
Base URL: `http://localhost:8080/api/produits`

- GET `/` — List all produits
- GET `/{id}` — Get a produit by id
- POST `/` — Create a produit
  - Body (JSON):
    ```json
    {
      "nom": "Produit X",
      "description": "Description X",
      "prix": 99.9
    }
    ```
- PUT `/{id}` — Update an existing produit
  - Body: same shape as POST
- DELETE `/{id}` — Delete by id
- GET `/search?nom=mot` — Search by partial name (case-insensitive)

Example cURL commands:
- List: `curl http://localhost:8080/api/produits`
- Get by id: `curl http://localhost:8080/api/produits/1`
- Create:
  ```bash
  curl -X POST http://localhost:8080/api/produits \
       -H "Content-Type: application/json" \
       -d '{"nom":"Nouveau","description":"Desc","prix":12.5}'
  ```
- Update:
  ```bash
  curl -X PUT http://localhost:8080/api/produits/1 \
       -H "Content-Type: application/json" \
       -d '{"nom":"MAJ","description":"Desc","prix":22.0}'
  ```
- Delete: `curl -X DELETE http://localhost:8080/api/produits/1`
- Search: `curl "http://localhost:8080/api/produits/search?nom=pro"`

## Scripts and useful Gradle tasks
Using the Gradle Wrapper:
- Build: `./gradlew build` (or `gradlew.bat` on Windows)
- Run: `./gradlew bootRun`
- Tests: `./gradlew test`
- Clean: `./gradlew clean`
- Package runnable JAR: `./gradlew bootJar`

## Environment and configuration
Application properties file: `src/main/resources/application.properties`
- `spring.application.name=spring-tp-couplage`

Common overrides (can be set via environment variables or command line):
- Server port: `SERVER_PORT=9090` or `--server.port=9090`
- Logging level (example): `--logging.level.root=INFO`

Note: There is no database configuration; the service stores data in-memory and preloads three sample produits on startup.

## Tests
- Run unit tests: `./gradlew test`
- Current tests: `SpringTpCouplageApplicationTests` with a basic context load check

## Project structure
```
.
├─ build.gradle
├─ settings.gradle
├─ gradlew / gradlew.bat
├─ gradle/wrapper/
├─ HELP.md
├─ src/
│  ├─ main/java/com/tp/
│  │  ├─ SpringTpCouplageApplication.java   # Entry point
│  │  ├─ controller/ProduitController.java  # REST endpoints
│  │  ├─ service/ProduitService.java        # In-memory service
│  │  └─ model/Produit.java                 # DTO/model
│  ├─ main/resources/application.properties  # Spring config
│  └─ test/java/com/tp/SpringTpCouplageApplicationTests.java
```

## License
TODO: Add a license file (e.g., MIT, Apache 2.0) or clarify licensing terms for this repository.

## Additional notes
- HELP.md includes links to Spring and Gradle documentation.
- If you plan to add persistence (JPA, database), Docker, or CI, document the changes here. TODOs:
  - TODO: Database configuration (if introduced in the future)
  - TODO: Dockerfile and run instructions (if containerization is added)
  - TODO: CI status and badges (if CI is configured)
