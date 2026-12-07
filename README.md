# Cucumber + REST Assured

An example of utilizing the code from the [api-automation-framework-with-layered-architecture](https://github.com/ArthurPro123/api-automation-framework-with-layered-architecture) for **acceptance test-driven development (ATDD)**.

Built on the layered **Payloads → Checks ← Requests** architecture from [*Testing Web APIs*](https://github.com/mwinteringham/api-framework) by Mark Winteringham, via the [api-automation-framework-with-layered-architecture](https://github.com/ArthurPro123/api-automation-framework-with-layered-architecture) project.


## Requirements
- Java 17
- Maven 3.8+

## Run
```bash
mvn test
```

## Layout
- `src/test/resources/features/` – Cucumber `feature` files
- `src/test/java/com/codesn/atdd/` – Cucumber runner & step definitions
- `src/test/java/com/codesn/requests/` – abstract HTTP requests (Booking, Auth)
- `src/test/java/com/codesn/payloads/` – Jackson POJOs for request/response bodies

## License
MIT (inherited from the upstream frameworks)
