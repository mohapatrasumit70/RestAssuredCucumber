package com.sumit.api.stepdefinitions;


import com.sumit.api.clients.AuthenticationApiClient;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.testng.Assert;

public class UserProfileSteps {

    private final AuthenticationApiClient authenticationApiClient =
            new AuthenticationApiClient();

    private Response response;

    @When("user requests profile details")
    public void user_requests_profile_details() {

        response = authenticationApiClient.getUserProfile();

        System.out.println("Status Code : " + response.statusCode());
        System.out.println(response.asPrettyString());
    }

    @Then("profile should be returned successfully")
    public void profile_should_be_returned_successfully() {

        Assert.assertEquals(response.statusCode(), 200);

        Assert.assertTrue(response.jsonPath().getBoolean("success"));

        Assert.assertNotNull(response.jsonPath().getString("user.email"));
    }
}