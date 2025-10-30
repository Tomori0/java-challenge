### How to use this spring-boot project

- Install packages with `mvn package`
- Run `mvn spring-boot:run` for starting the application (or use your IDE)

Application (with the embedded H2 database) is ready to be used ! You can access the url below for testing it :

- Swagger UI : http://localhost:8080/swagger-ui.html
- H2 UI : http://localhost:8080/h2-console

> Don't forget to set the `JDBC URL` value as `jdbc:h2:mem:testdb` for H2 UI.



### Instructions

- download the zip file of this project
- create a repository in your own github named 'java-challenge'
- clone your repository in a folder on your machine
- extract the zip file in this folder
- commit and push

- Enhance the code in any ways you can see, you are free! Some possibilities:
  - Add tests
  - Change syntax
  - Protect controller end points
  - Add caching logic for database calls
  - Improve doc and comments
  - Fix any bug you might find
- Edit readme.md and add any comments. It can be about what you did, what you would have done if you had more time, etc.
- Send us the link of your repository.

#### Restrictions
- use java 8


#### What we will look for
- Readability of your code
- Documentation
- Comments in your code 
- Appropriate usage of spring boot
- Appropriate usage of packages
- Is the application running as expected
- No performance issues

#### Your experience in Java

Please let us know more about your Java experience in a few sentences. For example:

- I have 3 years experience in Java and I started to use Spring Boot from last year
- I'm a beginner and just recently learned Spring Boot
- I know Spring Boot very well and have been using it for many years


---

### What was improved in this challenge

- Added endpoint protection with Spring Security (HTTP Basic)
  - Users:
    - user/password → role USER (can read and create/update)
    - admin/admin → roles USER, ADMIN (can also delete)
  - All `/api/v1/**` endpoints now require authentication.
  - `DELETE /api/v1/**` requires role `ADMIN`.
  - Swagger and H2 console are left open for convenience.
- Added caching for database calls
  - `EmployeeService.retrieveEmployees()` and `getEmployee(id)` are cached.
  - All write operations (save/update/delete) evict caches to keep data consistent.
- Improved controller and service semantics
  - Proper `@RequestBody` usage and `ResponseEntity` with correct HTTP status codes.
  - Bean Validation on `Employee` fields: `name` and `department` must be non-blank; `salary` must be present and >= 0.
  - Global exception handling returns friendly JSON for validation errors and 404.
  - Dedicated `NotFoundException` for missing resources.
- Added tests
  - `EmployeeControllerSecurityTests` exercises security rules with MockMvc.
  - `EmployeeServiceImplTests` validates caching behavior and not-found handling using Mockito.
- Documentation and comments improved in code.

### How to run

- Build: `mvn clean package`
- Run: `mvn spring-boot:run`
- Swagger UI: http://localhost:8080/swagger-ui.html
- H2 Console: http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:testdb`)

### Authentication

Use HTTP Basic auth when calling `/api/v1/**` endpoints:
- USER: `user` / `password`
- ADMIN: `admin` / `admin`

Examples with curl:
```
# List employees (as user)
curl -u user:password http://localhost:8080/api/v1/employees

# Create employee
curl -u user:password -H "Content-Type: application/json" -d '{"name":"Alice","salary":5000,"department":"IT"}' \
  -X POST http://localhost:8080/api/v1/employees -i

# Delete employee (requires admin)
curl -u admin:admin -X DELETE http://localhost:8080/api/v1/employees/1 -i
```

### Notes and trade-offs

- For simplicity, caching uses Spring's in-memory `ConcurrentMapCacheManager`. In production, a distributed cache (e.g., Redis) would be preferred.
- Security is configured with in-memory users. For real deployments, wire to a user store (DB/LDAP/OAuth2).
- The project uses JUnit 4 with Spring Boot 2.1.x to match the original setup.
- Lombok was updated to `1.18.32` to fix a local compilation issue with JDK/tooling.

### My experience

- I have 8 years of experience in Java and have been using Spring Boot since 2018.
- I know Spring Boot very well and have been using it for many years
- I work with MySQL, PostgreSQL, Oracle, and MSSQL in Java.
- I have experience working with Redis, MongoDB in Java 
- I have experience working with RabbitMQ in Java
- I have experience using AWS cloud services, including Lambda, ECR, ECS, EC2, Amplify, DynamoDB, CloudWatch, API Gateway, Step Functions, and S3
- I have experience working with React (JavaScript/TypeScript) and Node.js. 
- I also have experience developing applications in Golang.