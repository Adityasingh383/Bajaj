FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

COPY target/bfhl-api-1.0.0.jar app.jar

EXPOSE 8080

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar -Dserver.port=$PORT"]
