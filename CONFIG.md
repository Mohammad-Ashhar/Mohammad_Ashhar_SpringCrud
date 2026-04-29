# Environment Configuration Guide

## Local Development

Create `.env.local` file in project root:
```properties
DB_HOST=localhost
DB_PORT=5432
DB_NAME=studentdb
DB_USER=postgres
DB_PASSWORD=postgres
DB_SSLMODE=disable
PORT=8080
```

## Replit Database

If using Replit PostgreSQL:
```properties
DB_HOST=your-replit-host
DB_PORT=5432
DB_NAME=your_database
DB_USER=your_username
DB_PASSWORD=your_password
DB_SSLMODE=require
PORT=8080
```

## Production (AWS RDS)

```properties
DB_HOST=your-rds-endpoint.rds.amazonaws.com
DB_PORT=5432
DB_NAME=studentdb
DB_USER=admin
DB_PASSWORD=your_secure_password
DB_SSLMODE=require
PORT=80
```

## Docker Environment

```bash
docker build -t student-manager:latest .

docker-compose up -d
```

## Spring Profiles

Run with specific profile:
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=dev"

mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=prod"
```

Create `application-dev.properties` and `application-prod.properties` for profile-specific configs.
