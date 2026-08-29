package com.getRequest;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.*;

import static io.restassured.RestAssured.given;

public class getData {

    @Test
    public void getResponsecode(){
       Response resp =  RestAssured.get("https://openweathermap.org/");
      int status = resp.getStatusCode();
        System.out.println( "status - " + status);
        Assert.assertEquals(200, status);
    }

    @Test
    public  void testBody(){
        Response resp = RestAssured.get("https://openweathermap.org/");
        String data = resp.asString();
        System.out.println( "Data - " + data);
        System.out.println("Response Time - " + resp.getTime());

    }

    @Test
    public void postRequest(){

        RequestSpecification req= given().header("Content-Type", "application/json");
        Map<String, Object> body = new HashMap<>();
        body.put("id", "25");
        body.put("title", "English");

        given().contentType(ContentType.JSON).body(body).
                when().post("").
                then().statusCode(201);


    }
}
