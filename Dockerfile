FROM openjdk:21-jdk-slim

WORKDIR /app

# Install Maven
RUN apt-get update && apt-get install -y maven && rm -rf /var/lib/apt/lists/*

# Copy project files
COPY . .

# Build application
RUN mvn clean package -DskipTests

# Run application
CMD ["java", "-jar", "target/student-management-*.jar"]

EXPOSE 8080
