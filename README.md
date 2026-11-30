# sonarqube-demo

A tiny Java application built with Maven and tested with JUnit 5.

## Build and run

Requires JDK 21+ and Maven on `PATH`. Dependencies are resolved from Maven Central on the first build.

```bash
mvn test               # compile and run tests
mvn compile exec:java  # compile and run the app
mvn package            # build the jar
java -jar target/sonarqube-demo-1.0-SNAPSHOT.jar
```

Output:

```text
3 + 4 = 7
12 / 4 = 3
```
