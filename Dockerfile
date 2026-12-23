FROM amazoncorretto:21-al2023 AS build
RUN dnf install -y tar gzip && dnf clean all
WORKDIR /build
COPY complete/ .
RUN chmod +x mvnw && ./mvnw --batch-mode clean verify

FROM amazoncorretto:21-al2023
WORKDIR /app
COPY --from=build /build/target/spring-boot-complete-0.0.1-SNAPSHOT.jar app.jar
USER 10001:10001
EXPOSE 8080
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=70.0", "-jar", "/app/app.jar"]
