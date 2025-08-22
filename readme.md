# RestAssured API Testing — Java

A concise, production-minded single-page guide for the RestAssured-based API test suite included in this repository.
Designed to be readable in \~2 minutes and drop-in ready for developers who want clear examples, configuration tips, and best practices.

---

## Overview

This project demonstrates clean, maintainable API tests in Java using **RestAssured** and **TestNG** (or JUnit). It contains focused examples for the primary HTTP operations: `GET`, `POST`, `PUT`, `PATCH`, and `DELETE`. Tests are structured for clarity and easy extension into CI/CD pipelines.

---

## Prerequisites

* Java 11+ (or your project JVM)
* Maven or Gradle
* IDE: IntelliJ IDEA or VS Code
* `git` and GitHub access (optional)
* Recommended dependencies (Maven coordinates):

```xml
<!-- RestAssured -->
<dependency>
  <groupId>io.rest-assured</groupId>
  <artifactId>rest-assured</artifactId>
  <version>5.3.0</version>
  <scope>test</scope>
</dependency>
<!-- TestNG (or use JUnit) -->
<dependency>
  <groupId>org.testng</groupId>
  <artifactId>testng</artifactId>
  <version>7.9.0</version>
  <scope>test</scope>
</dependency>
<!-- Optional: Hamcrest for readable assertions -->
<dependency>
  <groupId>org.hamcrest</groupId>
  <artifactId>hamcrest</artifactId>
  <version>2.2</version>
  <scope>test</scope>
</dependency>
```

---

## Typical imports (TestNG style)

```java
import io.restassured.RestAssured;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
```

---

## Quick configuration

Set base URI and common timeouts once (e.g., in a `@BeforeClass` or test base class):

```java
@BeforeClass
public void setup() {
  RestAssured.baseURI = System.getProperty("base.uri", "https://api.example.com");
  RestAssured.port = 443; // if needed
  RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
}
```

**Tip:** Keep environment-specific values (base URI, credentials) in `config.properties` or environment variables.

---

## Core use-cases & concise examples

### GET — read / validate

```java
given()
  .queryParam("page", 1)
.when()
  .get("/users")
.then()
  .assertThat()
  .statusCode(200)
  .body("data.size()", greaterThan(0));
```

**Use when:** Verifying resource retrieval, response schema fragments, pagination.

---

### POST — create resource

```java
String payload = """
  {
    "name": "John Doe",
    "email": "john@example.com"
  }
""";

given()
  .header("Content-Type","application/json")
  .body(payload)
.when()
  .post("/users")
.then()
  .statusCode(201)
  .body("id", notNullValue());
```

**Use when:** Creating test fixtures or verifying create flows. Clean up created resources in teardown when possible.

---

### PUT / PATCH — update resource

```java
// PUT (replace)
given().contentType("application/json")
      .body(updatedPayload)
.when()
      .put("/users/{id}", userId)
.then().statusCode(200);

// PATCH (partial)
given().contentType("application/json")
      .body(partialPayload)
.when()
      .patch("/users/{id}", userId)
.then().statusCode(200)
      .body("name", equalTo("Updated Name"));
```

**Use when:** PUT for full replacement; PATCH for partial updates.

---

### DELETE — remove resource

```java
when()
  .delete("/users/{id}", userId)
.then()
  .statusCode(anyOf(is(200), is(204)));
```

**Use when:** Cleaning up resources created during tests.

---

## Assertions & validation tips

* Always assert **status code** first.
* Validate meaningful fields in the JSON body, not just existence.
* Use `response.time()` for performance assertions if required.
* Leverage JSON path and Hamcrest matchers for expressive checks:

  ```java
  .body("data.email", hasItem("john@example.com"))
  ```

---

## Reusability patterns

* **RequestSpecification** and **ResponseSpecification** to centralize headers, auth, common checks.
* **Factory or helper classes** for payload builders and test data.
* **Environment abstraction**: read baseURI / tokens from `System.getenv()` or `config.properties`.

---

## Logging & debugging

* Enable request/response logging on failures:

  ```java
  RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
  ```
* Use `.log().all()` or `.log().body()` selectively during development only.

---

## Project structure (recommended)

```
/src
  /test
    /java
      /com.example.tests
        APITests.java
        GetAndPost.java
        PutPatchDelete.java
    /resources
      config.properties
pom.xml
README.md
```

---

## Running tests

* From terminal:

```bash
mvn clean test
```

* Or run specific test classes from your IDE.

---

## Common pitfalls & how to avoid them

* **Hardcoded endpoints/credentials** — use config or env variables.
* **Not cleaning test data** — delete or isolate resources created during tests.
* **Flaky assertions** — prefer stable assertions (status, id presence) and avoid ordering-dependent checks.
* **Ignoring timeouts** — set explicit timeouts for slow endpoints.

---

## Extending the suite

* Add schema validation (JSON Schema) for contract checks.
* Integrate with CI (GitHub Actions, Jenkins) to run on PRs.
* Add reporting (Allure, Surefire reports) for visibility.

---

## Maintainer

‍💻 *Maintained by* [Atal Kumar](https://github.com/atal-k/)


---
