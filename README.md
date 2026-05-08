# Employee CRUD (Spring Boot)

Project can be built with Maven (pom.xml present) or Gradle (build.gradle present).

If you prefer Gradle, generate the Gradle Wrapper locally (recommended) then build/run:

PowerShell (Windows):

```powershell
cd 'C:\Users\nam\IdeaProjects\untitled'

# If you have gradle installed globally, generate the wrapper (one-time):
gradle wrapper --gradle-version 8.4.1

# Then build and run using the wrapper (or use your system gradle):
.\gradlew.bat build
.\gradlew.bat bootRun

# Or run the produced jar after build:
java -jar build\libs\employee-crud-0.0.1-SNAPSHOT.jar
```

If you don't have Gradle installed and don't want to generate the wrapper, you can also use Maven as before:

```powershell
mvn clean package
mvn spring-boot:run
```

H2 Console: http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:employeesdb, user: sa)

