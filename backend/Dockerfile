FROM eclipse-temurin:17-jre
WORKDIR /app
COPY target/*.jar app.jar
RUN mkdir -p /var/log/jokerdeck
EXPOSE 8080
ENV SPRING_PROFILES_ACTIVE=prod
ENTRYPOINT ["java", "-jar", "app.jar"]
