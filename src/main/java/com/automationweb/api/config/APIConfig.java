package com.automationweb.api.config;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class APIConfig {


    public static RequestSpecification getRequestSpec(){

        RequestSpecification req= new RequestSpecBuilder().setBaseUri("https://automationexercise.com")
                .setContentType("application/x-www-form-urlencoded").build();
        return  req;

        //Second way to write this -
        // RequestSpecification request = given().baseUri("https://automationexercise.com").contentType("application/x-www-form-urlencoded");
        //return request

    }
}
