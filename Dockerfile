FROM eclipse-temurin:17

LABEL author=mitocode.com

COPY target/acorsystem-acrm-contact-type-service-0.0.1-SNAPSHOT.jar app.jar

ENTRYPOINT ["java", "-jar", "/app.jar"]