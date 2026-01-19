# Taskbook

Simple task ledger web app built with Spring Boot and MySQL.

## Setup

1. Create a MySQL database:

```sql
CREATE DATABASE taskbook DEFAULT CHARACTER SET utf8mb4;
```

2. Update credentials in `src/main/resources/application.yml`.
3. Run the app:

```bash
mvn spring-boot:run
```

Open http://localhost:8080
