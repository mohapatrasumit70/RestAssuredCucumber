package com.sumit.api.models;



import lombok.Data;

@Data
public class Pagination {

    private int total;
    private int page;
    private int limit;
    private int totalPages;

}