# hms-emergency-service

ER Queues and Triage.

## Entity Relationship Diagram (Local Domain)

```mermaid
erDiagram
    EMERGENCY_QUEUE ||--|| TRIAGE_ASSESSMENT : requires
```

## Setup Instructions
1. Navigate to this directory.
2. Run `mvn clean install`.
3. Start via `mvn spring-boot:run` or docker-compose.
