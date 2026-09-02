package com.getRequest;

import com.automationweb.api.config.APIConfig;
import com.automationweb.api.config.Endpoints;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class DeleteDataTest {

    @Test
    public void deleteUserAccount(){

       Response res = given().baseUri("https://automationexercise.com/").formParam("email","alice.test123@example.com").
                formParam("password","Test@123").log().all().
                when().delete(Endpoints.DELETE_USER_ACCOUNT);


       res.prettyPrint();
        Assert.assertEquals(res.jsonPath().getInt("responseCode"), 200, "Incorrect HTTP status code");
        Assert.assertEquals(res.jsonPath().getString("message"), "Account deleted!", "message is wrong");


    }
}
