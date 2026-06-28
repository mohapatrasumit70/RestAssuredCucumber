package com.sumit.api.utils;

import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import org.apache.logging.log4j.Logger;

/**
 * Wraps REST Assured's JSON Schema Validator module for clean, reusable schema assertions.
 * Schema files live under src/test/resources/schemas/.
 */
public final class JsonSchemaValidatorUtil {

    private static final Logger log = LoggerUtil.getLogger(JsonSchemaValidatorUtil.class);
    private static final String SCHEMA_BASE_PATH = "schemas/";

    private JsonSchemaValidatorUtil() {
        // utility class
    }

    public static void validateSchema(Response response, String schemaFileName) {
        log.info("Validating response against schema: {}", schemaFileName);
        response.then().assertThat()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath(SCHEMA_BASE_PATH + schemaFileName));
        log.info("Schema validation passed for: {}", schemaFileName);
    }
}
