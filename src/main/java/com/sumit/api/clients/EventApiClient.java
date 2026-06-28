package com.sumit.api.clients;


import io.restassured.response.Response;

import java.util.Map;

import com.sumit.api.EndPoints.Endpoints;

public class EventApiClient extends BaseApiClient {

    /**
     * Get all events using query parameters
     */
    public Response getEvents(Map<String, Object> queryParams) {

        return getWithQueryParams(Endpoints.EVENTS, queryParams);

    }

}