FROM eclipse-temurin

WORKDIR /app

COPY target/studentmanagement-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8081

# java jar app.jar
ENTRYPOINT ["java","-jar","app.jar"]