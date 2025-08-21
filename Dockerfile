FROM eclipse-temurin:23-jdk
WORKDIR /app
COPY target/wallet-service.jar app.jar
ENTRYPOINT ["java","-jar","app.jar"]