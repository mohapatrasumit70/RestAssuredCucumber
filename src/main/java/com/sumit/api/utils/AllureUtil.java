package com.sumit.api.utils;

import io.qameta.allure.Attachment;

public class AllureUtil {

    @Attachment(value = "Request", type = "application/json")
    public static String attachRequest(String request) {
        return request;
    }

    @Attachment(value = "Response", type = "application/json")
    public static String attachResponse(String response) {
        return response;
    }

    @Attachment(value = "Log", type = "text/plain")
    public static String attachLog(String log) {
        return log;
    }
}