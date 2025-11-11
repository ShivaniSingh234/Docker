FROM eclipse-temurin:21-jdk
EXPOSE 9090
ADD target/docker-demo-app.jar docker-demo-app.jar
ENTRYPOINT ["java","-jar", "/docker-demo-app.jar"]
