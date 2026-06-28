package com.sumit.api.models;


import lombok.Data;

import java.util.List;

@Data
public class EventResponse {

    private boolean success;

    private List<Event> data;

    private Pagination pagination;

}