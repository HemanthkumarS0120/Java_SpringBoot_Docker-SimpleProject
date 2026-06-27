FROM eclipse-temurin:21

LABEL mentainer="hemanthkumar882001@gmail.com"

WORKDIR /app

COPY target/docker-demo-0.0.1-SNAPSHOT.jar /app/springboot-docker-demo.jar

ENTRYPOINT ["java","-jar","springboot-docker-demo.jar"]