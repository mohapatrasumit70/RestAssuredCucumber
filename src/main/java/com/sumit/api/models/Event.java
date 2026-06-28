package com.sumit.api.models;



import lombok.Data;



import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Event {

    private int id;
    private String title;
    private String description;
    private String category;
    private String venue;
    private String city;
    private String eventDate;
    private int price;
    private int totalSeats;
    private int availableSeats;
    private String imageUrl;
    private String createdAt;
    private String updatedAt;

    // getters & setters
}