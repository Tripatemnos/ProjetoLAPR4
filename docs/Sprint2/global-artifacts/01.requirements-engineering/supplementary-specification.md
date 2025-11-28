# Supplementary Specification (FURPS+)

## Functionality

_Specifies functionalities that: (i) are common across several US/UC; (ii) are not related to US/UC, namely: Audit, Reporting and Security._

- Implementation of business rules that ensure **validity and consistency of data** during registration and updating of glossary elements and domain model.
- Guarantee that the concepts defined in the glossary are directly reflected in the domain model.
- Automatic validation of the domain model structure, ensuring consistency and integrity without requiring a specific use case.

---

## Usability

_Evaluates the user interface: aesthetics, help, consistency, etc._

- The team must:
    - Adopt **best practices in object-oriented (OO) analysis and design**;
    - Use recognized **coding conventions**, such as **CamelCase**;
    - Document the code using **Javadoc**, ensuring readability and maintainability.
- All figures and diagrams (e.g., domain model, product structure) must be stored in **SVG format**, allowing greater flexibility and quality visualization.
- Interfaces and textual outputs must follow principles of **clarity and consistency**, promoting a coherent experience starting in Sprint 1.

---

## Reliability

_Refers to software integrity, compliance, and interoperability._

- The database will serve as the main repository of information and must:
    - Guarantee **referential and data integrity**;
    - Be hosted in a **remote DBMS**;
    - Be prepared from Sprint 1 to integrate data related to the product structure and domain entities.

---

## Performance

_Evaluates performance requirements: response time, memory consumption, load capacity, etc._

- For Sprint 1:
    - Operations related to glossary definition and domain model construction must be **executed locally with immediate response time**.
    - Generated diagrams (e.g., UML) should load without noticeable delays.
    - The modeling should be optimized so as not to impact performance even with complex structures.

---

## Supportability

_Testability, maintainability, scalability, among others._

- The application will be developed in **Java**, with:
    - **H2** for database creation and connection;
    - **PL/SQL** for database management;
    - **C/C++/Assembly** for interaction with stations (in future phases).
- The object-oriented architecture is designed for:
    - **Easy maintenance and evolution**;
    - Addition of new features in future sprints.
- The class structure must reflect the domain model, respecting principles of cohesion, encapsulation, and low coupling.

---

## + "+" Extensions (Constraints)

### Design Constraints

- Main language: **Java**
- Mandatory tools:
    - **PlantUML** for modeling;
    - **Visual Paradigm** for domain diagrams;
    - **GitHub** as repository;
- Required patterns:
    - Domain-driven design (DDD)
    - Clear separation between **business, presentation, and data layers**

---

### Implementation Constraints

- Code must follow:
    - **Naming conventions** like CamelCase;
    - Documentation with **Javadoc**;
    - Automation and build scripts (planned in US105) must support CI/CD;
- The system must ensure that all information is synchronized with the validated **domain model**.

---

### Interface Constraints

- External interfaces planned for Sprint 1 include:
    - Modeling tools that generate/consume **SVG**;
    - GitHub repository for collaboration and sharing;
- For future integrations, CSV and other file formats will be used for interoperability.

---

### Physical Constraints

- No specific physical requirements in Sprint 1;
- The system must run in **local development environments** with minimal requirements:
    - Java 11+
    - Code editor/IDE (e.g., IntelliJ, Eclipse, Geany)
    - Internet access to sync with GitHub
