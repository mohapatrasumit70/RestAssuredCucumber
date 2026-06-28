package com.sumit.api.stepdefinitions;



import com.sumit.api.clients.EventApiClient;
import com.sumit.api.models.EventResponse;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.testng.Assert;

import java.util.HashMap;
import java.util.Map;

public class EventSteps {

    private final EventApiClient eventApiClient = new EventApiClient();

    private Response response;
    private EventResponse eventResponse;

    @When("user searches events with category {string} city {string} search {string} page {int} limit {int}")
    public void user_searches_events_with_category_city_search_page_limit(
            String category,
            String city,
            String search,
            Integer page,
            Integer limit) {

        Map<String, Object> queryParams = new HashMap<>();

        queryParams.put("category", category);
        queryParams.put("city", city);
        queryParams.put("search", search);
        queryParams.put("page", page);
        queryParams.put("limit", limit);

        response = eventApiClient.getEvents(queryParams);

        System.out.println(response.asPrettyString());

        eventResponse = response.as(EventResponse.class);
    }

    @Then("conference events should be returned successfully")
    public void conference_events_should_be_returned_successfully() {

        Assert.assertEquals(response.getStatusCode(), 200);

        Assert.assertTrue(eventResponse.isSuccess());

        Assert.assertFalse(eventResponse.getData().isEmpty());

        Assert.assertEquals(
                eventResponse.getData().get(0).getCategory(),
                "Conference");

        Assert.assertEquals(
                eventResponse.getData().get(0).getCity(),
                "Bangalore");
    }
}