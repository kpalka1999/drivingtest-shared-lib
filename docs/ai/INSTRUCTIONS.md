# Shared Java contracts

This is a Maven JAR, not an executable service. Keep DTOs, enums, shared exceptions and small pure helpers here only when multiple services use them. Put database access, remote calls, Spring beans and service-specific business logic in the owning service.

- Treat record fields, JSON names, enum values and validation annotations as API contracts. Check producers and consumers before changing them; prefer compatible evolution over renaming or deleting public fields. Use `src/main/java` and `pom.xml` as the source of truth.
- Keep runtime dependencies lean. The POM uses the Spring Boot parent with optional annotation/OpenAPI dependencies and a test starter; do not turn this library into a Boot application.
- From this repo (JDK 21) use `mvn verify` and `mvn install` only if downstream repos need to resolve this build locally. Run focused tests in affected consumers: building this JAR does not test them. Do not publish a package simply to test a change.

In the nested Windows checkout without system Maven, use `..\mvnw.cmd -f pom.xml` in place of `mvn`.
