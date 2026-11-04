FROM amazoncorretto:21

WORKDIR /app

COPY target/*.jar employee.jar

ENTRYPOINT ["java", "-jar", "employee.jar"]