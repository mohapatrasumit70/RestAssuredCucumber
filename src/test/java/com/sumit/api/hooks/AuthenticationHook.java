package com.sumit.api.hooks;

import com.sumit.api.clients.AuthenticationApiClient;
import com.sumit.api.context.ScenarioContext;
import com.sumit.api.models.LoginRequest;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.restassured.response.Response;

public class AuthenticationHook {

    @Before(order = 0)
    public void login(Scenario scenario) {

        // Skip login.feature
        if (scenario.getSourceTagNames().contains("@Login")) {
            return;
        }

        // Skip public APIs
        if (scenario.getSourceTagNames().contains("@Public")) {
            return;
        }

        // Don't login again if token already exists
        if (ScenarioContext.getToken() != null) {
            return;
        }

        LoginRequest request = new LoginRequest();
        request.setEmail("student@example.com");
        request.setPassword("secret123");

        AuthenticationApiClient api = new AuthenticationApiClient();

        Response response = api.login(request);

        if (response.statusCode() != 200) {
            throw new RuntimeException(
                    "Unable to login : "
                            + response.getBody().asPrettyString());
        }

        String token = response.jsonPath().getString("token");

        ScenarioContext.setToken(token);

        System.out.println("===============");
        System.out.println("AUTO LOGIN");
        System.out.println("TOKEN : " + token);
        System.out.println("===============");
    }
}