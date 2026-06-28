# GSSWeb Spring Boot Migration Notes

This project is being migrated from Struts 1.x to Spring Boot 2.7 (JDK 8).

## Current state

- Spring Boot entry point is `src/com/getac/gss/GssWebApplication.java`.
- Legacy Struts `ActionServlet` mapping has been removed from `WebContent/WEB-INF/web.xml`.
- Requests ending with `.do` are redirected by `src/com/getac/gss/web/LegacyDoRedirectController.java`.

## Build

```powershell
mvn -f "D:\code\GSSWeb\pom.xml" -DskipTests clean package
```

## Run

```powershell
java -jar "D:\code\GSSWeb\target\GSSWeb-1.0.1-SNAPSHOT.war"
```

## Focused redirect test

```powershell
mvn -f "D:\code\GSSWeb\pom.xml" -Dmaven.test.skip=false -Dtest=LegacyDoRedirectControllerTest test
```

## Next migration step

Migrate one `.do` flow at a time (for example login) to Spring MVC controllers and service classes, then remove remaining Struts dependencies.

