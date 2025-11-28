
# Planning - LPROG Practical Work

## Integrated Project – LAPR4

### Sprint 3
This document outlines the practical contributions of the LPROG course unit to Sprint 3 of the 2024/2025 Integrative Project at ISEP. It concentrates on the creation of ANTLR grammars, along with their corresponding listeners, visitors, and plugins, to support User Stories (US) US340, US341, US345, US346, US347, and US348. This work was incorporated into the Shodrone back-office platform to facilitate domain-specific language (DSL) validation and the generation of code for drone show performances. The team operated under an agile Scrum framework, which promoted collaborative development and ensured the fulfillment of LPROG's educational objectives.

## ➤ Project Context
The Shodrone project's central aim is to construct a back-office system for overseeing multimedia drone shows. This includes managing clients, processing show requests, maintaining figure catalogs, and running simulations. In Sprint 3, LPROG's responsibility was to engineer DSLs and the associated tooling required to analyze figure descriptions, drone programs, show compositions, and proposal documents. This effort was synchronized with other academic units (EAPLI, RCOMP, SCOMP, LAPR4) to produce a unified system, while complying with non-functional requirements (NFRs) like NFR09 (Java), NFR11 (ANTLR), and NFR02 (documentation).

## ➤ General Objectives
The main objectives for the LPROG team during Sprint 3 were:
- To engineer and construct ANTLR4 grammars for DSLs that cater to figures, drones, shows, and proposals.
- To create processing tools like listeners and visitors for validating and interpreting these DSLs, enabling a plugin-based architecture for the Shodrone system.
- To promote hands-on experience for all team members in grammar construction, ANTLR tool application, and plugin development.
- To adhere to an agile, collaborative framework featuring clear task allocation and consistent progress monitoring.
- To generate thorough documentation and a suite of test cases to validate all project deliverables.

## ➤ Team
The five-person team divided responsibilities to foster both collaboration and the distribution of knowledge, with assignments as follows:

| User Story | Assigned user |
| :--- | :--- |
| US340 DSL Plugin | Joaquim Gomes and Gonçalo Araújo |
| US341 Validate figure description | Adrian Freitas and Gonçalo Araújo |
| US345 Drone language Plugin | Ricardo Santos |
| US46 Validation of a drone program | Vasco Morgado |
| US347 Proposal generation | Adrian Freitas and Joaquim Gomes |
| US348 Show generation | Gonçalo Araújo and Vasco Morgado |

## ➤ Working Methodology
The team embraced an agile Scrum methodology in accordance with NFR01, incorporating the following practices:
- **Weekly Sprint Meetings**: Conducted during LAPR4 PL+OT sessions with the designated Scrum Master (the LAPR4 PL teacher) to assess progress and address any impediments.
- **Sprint Planning**: Tasks were outlined at the beginning of the sprint, with ongoing adjustments made in response to emerging dependencies and client feedback.
- **Pair Programming**: Utilized for developing intricate grammars and plugins to improve code quality and facilitate knowledge transfer.
- **Peer Reviews**: Implemented for all grammar files, Java source code, and test cases to uphold standards of consistency and correctness.
- **Source Code Management**: The team maintained a practice of frequent commits to the GitHub repository (NFR04), with daily updates to track progress.
- **Project Documentation**: All UML diagrams (generated with PlantUML, per NFR02) and markdown-based documents were organized within the repository's "docs" directory.

## ➤ ANTLR4, Listeners and Visitors
ANTLR4 was the chosen parser generator tool (NFR11), used to build grammars for the project's DSLs. It produced Java-based parsers from the grammar definitions (.g4 files), which allowed for both syntactic validation and semantic analysis. Listeners were employed for event-based validation that occurred as the parser traversed the syntax tree, while Visitors offered more granular control for complex tasks, such as template data processing. The entire logic for each DSL was encapsulated within plugins to seamlessly integrate with the main Shodrone back-office application.

### ▸ US340 DSL Plugin
*Responsible*: Joaquim Gomes and Gonçalo Araújo

*Description*:
- *US340* - As a Drone Tech, I want to deploy and configure a plugin to be used by the system to analyse the figure high-level description.

*Implementation*:
- The existing `FigureDSL.g4` was enhanced to incorporate version identifiers and more robust error-handling mechanisms.
- `FigureListener.java` was refined to verify semantic rules, including the validity of command sequences and the ranges of specified attributes.
- The system was integrated with `FigureDSLPlugin.java` to initiate validation whenever a user submits a new figure.
- Validation was confirmed using a standard set of figure example files to ensure reliable parsing and clear error feedback.

*Outcomes*: Guarantees that only syntactically and semantically valid figure descriptions are added to the system, which supports scalability and simplifies future DSL updates.

### ▸ US341 Validate Figure Description
*Responsible*: Adrian Freitas and Gonçalo Araújo

*Description*:
- *U341* - As a Show Designer, I want to validate the syntax of the figure description (DSL), so that I can register the figure in the system.

*Implementation*:
- Authored the `Drone.g4` grammar to define drone behavior, including velocity controls (for x, y, and z axes) and operational commands (start, move, exit).
- The grammar was organized into a `velocityBlock` for setting speed constraints and a `commandBlock` for outlining execution steps.
- A `DroneDSLPlugin.java` was created to handle the integration with the back-office system.
- The `DroneListener.java` was implemented to confirm the syntactical correctness of drone programs and their compatibility with existing drone hardware.
- Test files (`Drone1_Example.txt`, `Drone2_Example`) were created to verify the implementation.

*Outcomes*: Facilitates the validation of drone programs, confirming they are compatible with the available drone inventory (as per US240).

### ▸ US345 Drone language Plugin
*Responsible*: Ricardo Santos

*Description*:
- *U345* - As a Show Designer, I want to validate the syntax of the figure description (DSL), so that I can register the figure in the system.

*Implementation*:
- Authored the `Drone.g4` grammar to define drone behavior, including velocity controls (for x, y, and z axes) and operational commands (start, move, exit).
- The grammar was organized into a `velocityBlock` for setting speed constraints and a `commandBlock` for outlining execution steps.
- A `DroneDSLPlugin.java` was created to handle the integration with the back-office system.
- The `DroneListener.java` was implemented to confirm the syntactical correctness of drone programs and their compatibility with existing drone hardware.
- Test files (`Drone1_Example.txt`, `Drone2_Example`) were created to verify the implementation.

*Outcomes*: Facilitates the validation of drone programs, confirming they are compatible with the available drone inventory (as per US240).

### ▸ US346 Validation of a Drone Program
*Responsible*: Vasco Morgado

*Description*:
- *U346* - As a Show Designer, I want to validate the syntax of the figure description (DSL), so that I can register the figure in the system.

- *Implementation*:
- Authored the `Drone.g4` grammar to define drone behavior, including velocity controls (for x, y, and z axes) and operational commands (start, move, exit).
- The grammar was organized into a `velocityBlock` for setting speed constraints and a `commandBlock` for outlining execution steps.
- A `DroneDSLPlugin.java` was created to handle the integration with the back-office system.
- The `DroneListener.java` was implemented to confirm the syntactical correctness of drone programs and their compatibility with existing drone hardware.
- Test files (`Drone1_Example.txt`, `Drone2_Example`) were created to verify the implementation.

*Outcomes*: Facilitates the validation of drone programs, confirming they are compatible with the available drone inventory (as per US240).

### ▸ US347 Proposal generation
*Responsible*: Adrian Freitas and Joaquim Gomes

- *U347* - As a CRM Manager, I want the system to validate the proposal template and to generate the proposal document for the show proposal.

*Implementation*:
- Engineered `ShowTemplateDSL.g4` for validating templates, which supports dynamic placeholders, adaptable text blocks, and multiple languages (Portuguese, English).
- Created `ShowProposalDSL.g4` to check filled-out templates, verifying correct placeholder replacement and overall document structure.
- The template grammar defines distinct sections: `companyInfo`, `reference`, `body`, `insurance`, `closing`, `signature`, `pagebreak`, and `attachment`.
- A `TemplatePlugin.java` was developed, which uses `ShowTemplateListener.java` and `ShowTemplateVisitor.java` for template validation.
- A `ProposalValidatorPlugin.java`, containing `ShowProposalListener.java`, was implemented to validate the finalized proposals.
- A comprehensive set of test files was produced (`template1.txt`, `template2.txt`, `sample_DSL_template_1_customer_en.txt`, etc.).

*Outcomes*: Enables the automated generation of consistently formatted proposals that adhere to customer-specific requirements.

### ▸ US348 Show Generation
*Responsible*: Gonçalo Araújo and Vasco Morgado

- *U348* - As a Drone Tech, I want the system to generate the show high-level description from its set of figures, so that I can later generate the actual code for each drone.

*Implementation*:
- The `ShowDSL.g4` grammar was authored to define the rules for show identification and the arrangement of figure blocks.
- The grammar's structure was designed to confirm the validity of the overall show composition and the sequencing of figures.
- `ShowDSLPlugin.java` and `ShowListener.java` were developed to perform validation when a show is scheduled.
- A test file (`sample_DSL_show_1.txt`) was used to validate the show description logic.

*Outcomes*: Ensures that show descriptions are correctly structured and validated before they are used for the subsequent generation of individual drone programs.


## ➤ Validation
- **Unit Testing**: Every grammar underwent testing with a variety of example files to confirm its syntactic and semantic accuracy (e.g., `sample_DSL_figure_1.txt` for US341, `template1.txt` for US347).
- **Integration Testing**: All plugins were tested within the live back-office environment to guarantee smooth DSL validation and document creation processes.
- **Concurrent Test Development**: In line with TDD principles (NFR03), test cases were created in parallel with the grammars, covering both valid inputs and error conditions.
- **Collaborative Review**: Team members rigorously reviewed each other's grammar rules, listener/visitor logic, and test results to ensure high accuracy.
- **Issue and Progress Tracking**: All validation efforts were recorded as issues in GitHub (#249–#314), with commit messages linking back to specific test outcomes.

## ➤ Technical Decisions
- **ANTLR4**: The choice of ANTLR4 was driven by its powerful parsing features and seamless integration with Java, satisfying NFR09 and NFR11.
- **Listener vs. Visitor**: The team strategically employed Listeners for direct validation tasks (e.g., `DroneListener`), while Visitors were reserved for more complex operations requiring detailed tree manipulation, such as substituting placeholders in templates (`ShowTemplateVisitor`).
- **Modular Plugin Architecture**: Each User Story was implemented as a distinct plugin (e.g., `FigureDSLPlugin`, `ProposalValidatorPlugin`) to facilitate dynamic DSL loading and enhance system scalability.
- **Scalable Grammar Design**: Grammars were constructed with modular blocks (e.g., for headers, execution logic) to simplify future extensions and maintenance (see section 3.1.3).
- **Java Implementation**: The use of Java ensured full compatibility with the existing Shodrone technology stack (NFR09).

## ➤ Challenges and Resolutions
- **Issue**: Managing DSL versioning and planning for future migrations (section 3.1.3).
    * **Resolution**: Version identifiers were embedded within the grammars (e.g., in `FigureDSL.g4`), and rules were designed with backward compatibility in mind.
- **Issue**: Handling the complexity of validating proposal templates that contained dynamic placeholders (US347).
    * **Resolution**: A two-grammar strategy (`ShowTemplateDSL.g4` and `ShowProposalDSL.g4`) was adopted, combined with a visitor-based implementation for precise control over placeholder processing.
- **Issue**: Bridging knowledge gaps in ANTLR and DSL design across the team.
    * **Resolution**: The team utilized pair programming for difficult tasks and held informal knowledge-sharing sessions during Scrum meetings.
- **Issue**: Synchronizing LPROG-specific tasks with the timelines and dependencies of other course units (EAPLI, SCOMP).
    * **Resolution**: Task dependencies were explicitly managed via GitHub issues, and regular communication with the LAPR4 RUC helped clarify integration requirements.

In summary, the LPROG team successfully fulfilled all requirements for User Stories US340, US341, US345, US346, US347, and US348. This involved delivering a suite of robust ANTLR grammars, listeners, visitors, and plugins tailored for the Shodrone system. The project met the learning objectives of LPROG, integrated effectively into the larger project, and complied with all specified functional and non-functional requirements. The agile methodology, facilitated by tools like GitHub and Scrum, proved essential for effective teamwork and the production of high-quality results. The team is now well-prepared to tackle future developments and continue contributing to the project's overall success.
