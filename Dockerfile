FROM eclipse-temurin:21-jdk

# Set the working directory in the container
WORKDIR /app

# Copy the JAR file from the target directory to the container
COPY target/Jira-0.0.1-SNAPSHOT.jar /app/Jira-0.0.1-SNAPSHOT.jar

# Expose port 8080
EXPOSE 8080

# Define the command to run the application
ENTRYPOINT ["java", "-jar", "Jira-0.0.1-SNAPSHOT.jar"]
