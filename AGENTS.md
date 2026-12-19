# Campus room booking
A small Spring Boot web app to view, book and cancel campus rooms.

## Commands
- ./mvnw verify (compile and run all tests)
- ./mvnw spring-boot:run (start the app on http://localhost:8080)

## Rules
- Java 21, Spring Boot, Thymeleaf, Spring Data JPA, H2. Use jakarta.*
  imports, not javax.*.
- Organise code by feature (room, booking), not by layer.
- Use the terms defined in GLOSSARY.md, exactly, in class and method names too.
- Write a failing test before any code.
- Run ./mvnw verify before every commit.
- Never delete or weaken an existing test without asking.
## Agent skills

- When context nears exhaustion or a model limit hits mid-ticket, run @handoff first (tests run, failing state, exact next step) and save it under docs/handoffs/ before any wip commit.

### Issue tracker

GitHub Issues for `omaymaoulad/Software-factory` (use `gh`). See `docs/agents/issue-tracker.md`.

### Triage labels

Default triage role labels (same names in tracker). See `docs/agents/triage-labels.md`.

### Domain docs

Single-context layout (`GLOSSARY.md` + `docs/adr/`). See `docs/agents/domain.md`.
