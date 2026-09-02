package com.automationweb.api.models;

import com.automationweb.api.config.Endpoints;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class DeleteUserAPI {

    public Response deleteUserAccountAPI(String email, String password){

        return given().baseUri("https://automationexercise.com/").formParam("email",email).
                formParam("password",password).log().all().
                when().delete(Endpoints.DELETE_USER_ACCOUNT);

    }
}
