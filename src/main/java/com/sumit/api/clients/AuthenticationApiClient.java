package com.sumit.api.clients;


import java.util.Map;

import com.sumit.api.EndPoints.Endpoints;
import com.sumit.api.models.LoginRequest;
import com.sumit.api.models.RegisterRequest;
import io.restassured.response.Response;




public class AuthenticationApiClient extends BaseApiClient {

    public Response register(RegisterRequest request) {
        return post(Endpoints.REGISTER, request);
    }

    public Response login(LoginRequest request) {
        return post(Endpoints.LOGIN, request);
    }
    public Response getUserProfile() {
        return get(Endpoints.GET_PROFILE);
    }
    public Response getEvents(Map<String, Object> queryParams) {

        return getWithQueryParams(Endpoints.EVENTS, queryParams);

    }
}