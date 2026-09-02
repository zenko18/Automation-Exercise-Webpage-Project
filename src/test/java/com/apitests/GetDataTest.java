package com.getRequest;

import com.automationweb.api.config.APIConfig;
import com.automationweb.api.config.Endpoints;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.*;

import static io.restassured.RestAssured.given;

public class GetDataTest {

    @Test
    public void getResponseCode(){
       Response resp =  RestAssured.get("https://openweathermap.org/");
      int status = resp.getStatusCode();
        System.out.println( "status - " + status);
        Assert.assertEquals(status, 200);
    }

    @Test
    public  void validateBody(){
        Response resp = RestAssured.get("https://openweathermap.org/");
        String data = resp.asString();
        System.out.println( "Data - " + data);
        System.out.println("Response Time - " + resp.getTime());

    }

    @Test
    public  void getUserDetailByEmail()
    {
       Response res = given().spec(APIConfig.getRequestSpec()).
               queryParam("email", "alice.test123@example.com").
               when().get(Endpoints.GET_USER_BY_EMAIL);
       res.prettyPrint();

       int statusCode = res.getStatusCode();
       Assert.assertEquals(statusCode, 200, "GET user account detail by email is failed");
    }

    @Test
    public  void getProductList()
    {
       Response res= given().spec(APIConfig.getRequestSpec()).when().get(Endpoints.GET_ALL_PRODUCTS_LIST);
        res.prettyPrint();
        int statusCode = res.getStatusCode();
        Assert.assertEquals(statusCode, 200, "Get All Products List failed");
        System.out.println("Get All Products List successful");
    }
}
