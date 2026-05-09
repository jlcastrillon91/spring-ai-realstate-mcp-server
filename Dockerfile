FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Copy built JAR (run ./gradlew build first)
COPY build/libs/realestatecopilot-0.0.1-SNAPSHOT.jar /app/realestatecopilot.jar

# Set environment variables at runtime
ENV OPENAI_API_KEY=""

# Expose port for MCP server
EXPOSE 8080

# Health check
HEALTHCHECK --interval=30s --timeout=3s --start-period=5s --retries=3 \
  CMD wget --no-verbose --tries=1 --spider http://localhost:8080/actuator/health || exit 1

# Run the application
ENTRYPOINT ["java", "-jar", "/app/realestatecopilot.jar"]

