Simple Calculator - Jenkins + SonarQube

Project files:
- pom.xml: Maven configuration and JUnit 5 dependency
- Jenkinsfile: Jenkins pipeline with build, test, and SonarQube analysis
- src/main/java/com/calculator/Calculator.java: calculator source
- src/test/java/com/calculator/CalculatorTest.java: unit tests

Before running the pipeline:
1. In Jenkins Global Tool Configuration, confirm JDK installation name is exactly: JDK 25
2. Confirm Maven installation name is exactly: Maven-3.10
3. In Manage Jenkins > System, configure SonarQube server name exactly: MySonar
   and URL: http://localhost:9000
4. Configure the SonarQube authentication token in that server configuration
   (or use the credential already configured for your SonarQube server).
5. Ensure the SonarQube Scanner for Jenkins plugin is installed.
6. Push this project to the GitHub repository connected to your Jenkins job.

Run locally from the project folder:
  mvn clean verify

Note: The project targets Java 17 bytecode and can be built with JDK 25.
