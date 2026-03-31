FROM eclipse-temurin:21-jre
WORKDIR /app
COPY target/dpi-analyzer-0.0.1-SNAPSHOT.jar dpianalyzer-v1.0.jar
EXPOSE 9090
ENTRYPOINT ["java", "-jar", "dpianalyzer-v1.0.jar"]