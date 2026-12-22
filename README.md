# Hospital Management System

A Java Swing hospital-management assignment being developed with JDBC and MySQL.

## Technology
- Java 21
- Java Swing
- JDBC
- MySQL 8.4
- Maven
- GitHub Codespaces

## Modules
- Login
- Dashboard
- Doctor entry
- Patient registration
- Appointment management
- Appointment scheduling

## Run in GitHub Codespaces
1. Open this repository in a Codespace.
2. Wait for the Java development container and MySQL service to start.
3. Build the project:

   ```bash
   mvn clean compile
   ```

4. The database schema is initialized from `database/hospital.sql`.

## Database connection
The Codespace supplies these environment variables to the Java container:
- `DB_URL`
- `DB_USER`
- `DB_PASSWORD`

Do not commit real credentials. The values in `compose.yaml` are development-only placeholders.

## Current status
The original Swing assignment files are included as the starting point. JDBC integration and module testing are the next development steps.
