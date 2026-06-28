package com.sumit.api.config;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.LogConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.config.HttpClientConfig.httpClientConfig;
import static io.restassured.config.LogConfig.logConfig;

/**
 * Factory for building REST Assured Request/Response specifications.
 * Centralizes base URI, timeouts, headers and logging behaviour so
 * every API client shares one consistent configuration.
 */
public final class RestAssuredConfigFactory {

    private RestAssuredConfigFactory() {
        // utility class
    }

    public static RequestSpecification buildRequestSpec() {
        RestAssuredConfig config = RestAssuredConfig.config()
                .httpClient(httpClientConfig()
                        .setParam("http.connection.timeout", ConfigManager.getInt("connection.timeout.ms", 15000))
                        .setParam("http.socket.timeout", ConfigManager.requestTimeout()))
                .logConfig(logConfig().enableLoggingOfRequestAndResponseIfValidationFails(LogDetail.ALL));

        RequestSpecBuilder builder = new RequestSpecBuilder()
                .setBaseUri(ConfigManager.baseUri())
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .setConfig(config)
                .addHeader("x-api-key", ConfigManager.get("api.key", ""));

        return builder.build();
    }

    public static ResponseSpecification buildResponseSpec() {
        return new ResponseSpecBuilder()
                .expectResponseTime(org.hamcrest.Matchers.lessThan((long) ConfigManager.requestTimeout()))
                .build();
    }
}
