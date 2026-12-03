FROM eclipse-temurin:21.0.11_10-jdk-noble
WORKDIR /app/
COPY target/*.jar app.jar
EXPOSE 8181
ENV EMP_SERVICE_URL=http://localhost:8081/emp
CMD java -jar app.jar