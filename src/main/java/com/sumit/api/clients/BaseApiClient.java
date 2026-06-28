package com.sumit.api.clients;


import com.sumit.api.EndPoints.Endpoints;
import com.sumit.api.config.RestAssuredConfigFactory;
import com.sumit.api.context.ScenarioContext;
import com.sumit.api.listeners.RequestResponseLoggingFilter;
import com.sumit.api.utils.LoggerUtil;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.apache.logging.log4j.Logger;

import java.util.Map;

import static io.restassured.RestAssured.given;

public abstract class BaseApiClient {

    private static final Logger log = LoggerUtil.getLogger(BaseApiClient.class);

    protected RequestSpecification requestSpec() {

        RequestSpecification spec = given()
                .spec(RestAssuredConfigFactory.buildRequestSpec())
                .filter(new RequestResponseLoggingFilter());

        // Add Authorization header automatically if token is available
        if (ScenarioContext.getToken() != null && !ScenarioContext.getToken().isEmpty()) {
            spec.header("Authorization", "Bearer " + ScenarioContext.getToken());
        }

        return spec;
    }

    protected Response get(String endpoint) {
        log.info("GET {}", endpoint);
        return requestSpec().when().get(endpoint);
    }

    protected Response get(String endpoint, Map<String, ?> pathParams) {
        log.info("GET {} with pathParams={}", endpoint, pathParams);
        return requestSpec()
                .pathParams(pathParams)
                .when()
                .get(endpoint);
    }

    protected Response getWithQueryParams(String endpoint, Map<String, ?> queryParams) {
        log.info("GET {} with queryParams={}", endpoint, queryParams);
        return requestSpec()
                .queryParams(queryParams)
                .when()
                .get(endpoint);
    }

    protected Response post(String endpoint, Object body) {
        log.info("POST {}", endpoint);
        return requestSpec()
                .body(body)
                .when()
                .post(endpoint);
    }

    protected Response put(String endpoint, Object body, Map<String, ?> pathParams) {
        log.info("PUT {}", endpoint);
        return requestSpec()
                .pathParams(pathParams)
                .body(body)
                .when()
                .put(endpoint);
    }

    protected Response patch(String endpoint, Object body, Map<String, ?> pathParams) {
        log.info("PATCH {}", endpoint);
        return requestSpec()
                .pathParams(pathParams)
                .body(body)
                .when()
                .patch(endpoint);
    }

    protected Response delete(String endpoint, Map<String, ?> pathParams) {
        log.info("DELETE {}", endpoint);
        return requestSpec()
                .pathParams(pathParams)
                .when()
                .delete(endpoint);
    }
   
}