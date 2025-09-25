#this is the base image
FROM maven:3.9.9-eclipse-temurin-21 AS builder

WORKDIR /app

COPY pom.xml .

#everyitme we stop and start the container; if no changes has happened then it will cache the dependecy
RUN mvn dependency:go-offline -B

COPY src ./src

#package everything into a single jar file
RUN mvn clean package

#Starts a new stage called runner(much smaller in size than the build phase)
#Uses OpenJDK 21 as the base image.
#Contains Java runtime (JDK) + minimal Linux OS libraries.
#No Maven, no source code — lighter than the builder stage.
FROM openjdk:21-jdk AS runner

#Sets /app inside the container as the current working directory.
WORKDIR /app

COPY --from=builder ./app/target/billing-service-0.0.1-SNAPSHOT.jar ./app.jar

EXPOSE 4001
Expose 9001

ENTRYPOINT ["java", "-jar", "app.jar"]