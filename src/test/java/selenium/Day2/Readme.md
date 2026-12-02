# Day 2: Maven Project Basics

Maven manages Java dependencies and common build steps. This repository uses the root `pom.xml` to declare Selenium and test libraries.

## Standard layout

```text
pom.xml
src/
  main/java/
  main/resources/
  test/java/
  test/resources/
target/
```

`src/test/java/` contains the Selenium practice classes. `target/` is generated build output and should not be edited manually.

## Common Maven commands

- `mvn validate` checks project configuration.
- `mvn test-compile` compiles application and test sources.
- `mvn test` runs configured tests.
- `mvn package` creates the project artifact.

Dependencies belong in the root POM. Keep account credentials out of source files; supply them through local environment variables instead.
