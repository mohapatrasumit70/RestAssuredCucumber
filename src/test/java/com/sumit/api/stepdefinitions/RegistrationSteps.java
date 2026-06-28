package com.sumit.api.stepdefinitions;



import com.sumit.api.clients.AuthenticationApiClient;
import com.sumit.api.context.ScenarioContext;
import com.sumit.api.models.RegisterRequest;
import com.sumit.api.utils.FakerUtil;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.testng.Assert;

public class RegistrationSteps {

    private final RegisterRequest registerRequest = new RegisterRequest();
    private final AuthenticationApiClient authenticationApiClient = new AuthenticationApiClient();

    private Response response;
    
    @Given("user has valid registration details")
    public void user_has_valid_registration_details() {
        registerRequest.setEmail(FakerUtil.getEmail());
        registerRequest.setPassword(FakerUtil.getPassword());
    }
   

    @When("user sends registration request")
    public void user_sends_registration_request() {

        response = authenticationApiClient.register(registerRequest);

        System.out.println("Status Code : " + response.getStatusCode());
        System.out.println("Response : " + response.getBody().asPrettyString());
    }

    @Then("registration should be successful")
    public void registration_should_be_successful() {

        Assert.assertEquals(response.getStatusCode(), 201, "Status code mismatch");

        Assert.assertTrue(response.jsonPath().getBoolean("success"));

        String token = response.jsonPath().getString("token");
        Assert.assertNotNull(token);

        ScenarioContext.setToken(token);

        System.out.println("Bearer Token : " + ScenarioContext.getToken());
    }
}