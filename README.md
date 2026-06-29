# Java Spring Boot Docker Simple Project


A minimal Spring Boot web application containerized with Docker. This project demonstrates how to package a Spring Boot app into a Docker image using Eclipse Temurin JDK 21 as the base image.


---


## Table of Contents


- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Docker Setup](#docker-setup)
- [Getting Started](#getting-started)
- [Building the JAR](#building-the-jar)
- [Building the Docker Image](#building-the-docker-image)
- [Running the Container](#running-the-container)


---


## Tech Stack


| Technology     | Version       |
|----------------|---------------|
| Java           | 21            |
| Spring Boot    | 4.0.5         |
| Spring Web MVC | -             |
| Docker         | Any recent    |
| Maven          | Wrapper included |


---


## Project Structure


```
Java_SpringBoot_Docker-SimpleProject/
└── docker-demo/
    ├── .mvn/wrapper/
    ├── src/
    │   └── main/
    │       └── java/
    │           └── JavaSpringBoot/docker_demo/
    │               ├── DockerDemoApplication.java     # Spring Boot entry point
    │               └── controller/                    # REST controllers
    ├── Dockerfile                                     # Docker image definition
    ├── pom.xml
    ├── mvnw
    └── mvnw.cmd
```


---


## Docker Setup


The `Dockerfile` is located at `docker-demo/Dockerfile`:


```dockerfile
FROM eclipse-temurin:21
LABEL maintainer="hemanthkumar882001@gmail.com"
WORKDIR /app
COPY target/docker-demo-0.0.1-SNAPSHOT.jar /app/springboot-docker-demo.jar
ENTRYPOINT ["java", "-jar", "springboot-docker-demo.jar"]
```


**What it does:**
- Uses `eclipse-temurin:21` as the base image (Java 21 runtime)
- Sets `/app` as the working directory inside the container
- Copies the compiled Spring Boot JAR into the container
- Starts the application with `java -jar` on container launch


---


## Getting Started


### Prerequisites


- Java 21+
- Maven (or use the included `mvnw` wrapper)
- Docker Desktop installed and running


### Clone the Repository


```bash
git clone https://github.com/HemanthkumarS0120/Java_SpringBoot_Docker-SimpleProject.git
cd Java_SpringBoot_Docker-SimpleProject/docker-demo
```


---


## Building the JAR


**Linux/Mac:**
```bash
./mvnw clean package
```


**Windows:**
```bash
mvnw.cmd clean package
```


This produces `target/docker-demo-0.0.1-SNAPSHOT.jar`.


---


## Building the Docker Image


```bash
docker build -t springboot-docker-demo .
```


---


## Running the Container


```bash
docker run -p 8080:8080 springboot-docker-demo
```


The application starts on **http://localhost:8080**.


---


## Notes


- The JAR must be built (via `mvn package`) **before** running `docker build`, since the Dockerfile copies from the `target/` directory.
- The `eclipse-temurin:21` base image provides a production-grade JDK 21 runtime.



