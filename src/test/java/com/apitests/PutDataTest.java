package com.getRequest;

import com.automationweb.api.config.APIConfig;
import com.automationweb.api.config.Endpoints;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.security.PublicKey;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PutDataTest {

    @Test
    public void updateUserAccount(){

        Response res= given().spec(APIConfig.getRequestSpec()).formParam("name", "Alice Test")
                 .formParam("email", "alice.test123@example.com")
                .formParam("password", "Test@123")
                .formParam("title", "Mrs")
                .formParam("birth_date", "10")
                .formParam("birth_month", "2")
                .formParam("birth_year", "1995")
                .formParam("firstname", "Alice")
                .formParam("lastname", "Test")
                .formParam("company", "ABC Ltd")
                .formParam("address1", "10 Test Street")
                .formParam("address2", "Flat 1")
                .formParam("country", "United Kingdom")
                .formParam("zipcode", "SW1A 1AA")
                .formParam("state", "London")
                .formParam("city", "London")
                .formParam("mobile_number", "07111111111").
                when().put(Endpoints.UPDATE_USER_ACCOUNT);


             res.prettyPrint();

        Assert.assertEquals(res.statusCode(), 200, "Incorrect HTTP status code");
        Assert.assertEquals(res.jsonPath().getInt("responseCode"), 200,
                "Incorrect API responseCode. Make sure the email is already registered.");
        Assert.assertEquals(res.jsonPath().getString("message"), "User updated!",
                "Incorrect response message");

    }
}
