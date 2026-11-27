# Java Practice

Java practice covering data structures, algorithms, object-oriented design,
and unit testing with JUnit.

## Getting started

Install JDK 21. Use the included Gradle wrapper from the project root:

```sh
./gradlew test                                      # Run all tests
./gradlew test --tests '*FileSystemExampleTest'      # Run one test class
./gradlew bootRun                                   # Start the Spring Boot app
./gradlew build                                     # Build and run checks
./gradlew spotlessApply                             # Format Java code
```

## Folder structure

Each subfolder under `app/src/main/java/practice/java/` is a separate problem set,
potentially drawn from a different company's interview problem bank. Corresponding
tests live under `app/src/test/java/practice/java/` with matching folders.
