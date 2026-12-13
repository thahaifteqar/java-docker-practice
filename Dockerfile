FROM eclipse-temurin:21-jdk AS build
WORKDIR /src
COPY src/main/java/ ./java/
RUN mkdir -p /out/classes \
    && javac --release 17 -d /out/classes java/com/example/App.java \
    && jar --create --file /out/app.jar --main-class com.example.App -C /out/classes .

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /out/app.jar ./app.jar
USER 10001:10001
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
