FROM maven:3.9-eclipse-temurin-25 AS build

WORKDIR /app
COPY pom.xml .
RUN mvn -B -ntp dependency:go-offline
COPY src ./src
RUN mvn -B -ntp clean package

FROM tomcat:10.1-jdk25-temurin-noble

RUN rm -rf /usr/local/tomcat/webapps/*
COPY --from=build /app/target/btchap7-8-9.war /usr/local/tomcat/webapps/ROOT.war

ENV PORT=10000
EXPOSE 10000

CMD ["sh", "-c", "sed -i \"s/port=\\\"8080\\\"/address=\\\"0.0.0.0\\\" port=\\\"${PORT:-10000}\\\"/\" /usr/local/tomcat/conf/server.xml && exec catalina.sh run"]
