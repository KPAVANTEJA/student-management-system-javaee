
# Stage 1: Build the Maven WAR
FROM maven:3.9-eclipse-temurin-17 AS build

WORKDIR /app

COPY pom.xml .
RUN mvn dependency:go-offline

COPY src ./src

RUN mvn clean package -DskipTests


# Stage 2: Run on Tomcat 9
FROM tomcat:9.0-jdk17-temurin

# Remove default Tomcat applications
RUN rm -rf /usr/local/tomcat/webapps/*

# Copy generated WAR into Tomcat
COPY --from=build /app/target/*.war \
    /usr/local/tomcat/webapps/ROOT.war

# Render provides the HTTP port through PORT.
EXPOSE 8081

# Start Tomcat and listen on Render's port
CMD ["sh", "-c", "sed -i 's/port=\"8081\"/port=\"'\"${PORT:-8081}\"'\"/' /usr/local/tomcat/conf/server.xml && catalina.sh run"]
