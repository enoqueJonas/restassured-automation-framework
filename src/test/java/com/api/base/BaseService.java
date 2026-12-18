package com.api.base;

import static  io.restassured.RestAssured.*;

import com.api.filters.LoggingFilter;
import com.api.models.request.LoginRequest;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.SpecificationQuerier;

public class BaseService {

    static {
        RestAssured.filters(new LoggingFilter());
    }

    private static final String BASE_URL =
            "https://api.qaautomationlabs.com/";

    private RequestSpecification createRequest() {
        return given()
                .baseUri(BASE_URL)
                .accept(ContentType.JSON);
    }

    protected Response getRequest(String endpoint) {
        return createRequest()
                .get(endpoint);
    }

    protected Response getRequest(
            String tokenType,
            String token,
            String endpoint
    ) {
        return createRequest()
                .header("Authorization", tokenType + " " + token)
                .get(endpoint);
    }

    protected Response postRequest(Object payload, String endpoint) {
        return createRequest()
                .contentType(ContentType.JSON)
                .body(payload)
                .post(endpoint);
    }
}
