# Gradle Wrapper

This directory should contain the Gradle Wrapper files:

- gradle-wrapper.jar
- gradle-wrapper.properties

The `gradle-wrapper.jar` file is automatically downloaded when you first run the Gradle Wrapper (`./gradlew`).

To initialize the Gradle Wrapper, run:

```bash
gradle wrapper --gradle-version 8.9
```

Or simply run any Gradle command using the wrapper:

```bash
./gradlew build
```

The first time you run this, it will download the Gradle Wrapper JAR file and other necessary files.