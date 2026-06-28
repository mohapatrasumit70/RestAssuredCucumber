package com.sumit.api.stepdefinitions;


import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

import org.testng.Assert;
import com.sumit.api.clients.AuthenticationApiClient;
import com.sumit.api.context.ScenarioContext;
import com.sumit.api.models.LoginRequest;

public class AuthenticationSteps {

    private final LoginRequest loginRequest = new LoginRequest();
    private final AuthenticationApiClient authApiClient = new AuthenticationApiClient();
    private Response response;

    @Given("user enters email {string} and password {string}")
    public void user_enters_email_and_password(String email, String password) {
        loginRequest.setEmail(email);
        loginRequest.setPassword(password);
    }

    @When("user sends login request")
    public void user_sends_login_request() {
        response = authApiClient.login(loginRequest);
    }

    @Then("login should be successful")
    public void login_should_be_successful() {

        Assert.assertEquals(response.getStatusCode(), 200, "Status code mismatch");

        String token = response.jsonPath().getString("token");

        Assert.assertNotNull(token, "Token is null");

        ScenarioContext.setToken(token);

        System.out.println("Bearer Token : " + token);
    }
}