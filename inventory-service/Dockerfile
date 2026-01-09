
# ---------- BUILD STAGE ----------
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /build

# Copy entire multi-module project
COPY . .

# Build only inventory-service (with parent)
RUN mvn clean package -pl inventory-service -am -DskipTests

# ---------- RUNTIME STAGE ----------
FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY --from=build /build/inventory-service/target/*.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java","-jar","app.jar"]
