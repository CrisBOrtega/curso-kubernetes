FROM eclipse-temurin:21.0.3_9-jre-alpine
LABEL authors="User"

WORKDIR /app


COPY ./target/mscv-usuarios-0.0.1-SNAPSHOT.jar .

EXPOSE 8001

ENTRYPOINT ["java", "-jar" , "mscv-usuarios-0.0.1-SNAPSHOT.jar"]