
This repository is showing a problem when using Remember Me services from Spring Security.

When using token-based RememberMe services, then the controller advice for MaxUploadSizeExceededException is not executed and the REST API returns 401, even though the user accessing it is authenticated.


To run the project execute:
```shell
./mvnw verify --fail-at-end
```

The tests with Spring Boot 3 are passing.
The tests using a token-based RememberMe service in Spring Boot 4 are failing.
The tests without RememberMe services are passing in Spring Boot 4.

