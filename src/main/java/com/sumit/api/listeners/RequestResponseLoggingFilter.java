package com.sumit.api.listeners;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import org.apache.logging.log4j.Logger;
import com.sumit.api.utils.LoggerUtil;

/**
 * REST Assured Filter that intercepts every HTTP call made through the framework
 * and writes a structured request/response trace to logs/api-traffic.log.
 * Attach via .filter(new RequestResponseLoggingFilter()) on the RequestSpecification.
 */
public class RequestResponseLoggingFilter implements Filter {

    private static final Logger trafficLog = LoggerUtil.getApiTrafficLogger();

    @Override
    public Response filter(FilterableRequestSpecification requestSpec,
                            FilterableResponseSpecification responseSpec,
                            FilterContext ctx) {

        long startTime = System.currentTimeMillis();

        trafficLog.info("================ REQUEST ================");
        trafficLog.info("Method  : {}", requestSpec.getMethod());
        trafficLog.info("URI     : {}", requestSpec.getURI());
        trafficLog.info("Headers : {}", requestSpec.getHeaders());
        if (requestSpec.getBody() != null) {
            trafficLog.info("Body    : {}", requestSpec.getBody().toString());
        }

        Response response = ctx.next(requestSpec, responseSpec);

        long duration = System.currentTimeMillis() - startTime;

        trafficLog.info("================ RESPONSE ================");
        trafficLog.info("Status  : {}", response.getStatusCode());
        trafficLog.info("Time    : {} ms", duration);
        trafficLog.info("Headers : {}", response.getHeaders());
        trafficLog.info("Body    : {}", response.getBody().asPrettyString());
        trafficLog.info("===========================================");

        return response;
    }
}
