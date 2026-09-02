package com.automationweb.api.models;

import com.automationweb.api.config.APIConfig;
import com.automationweb.api.config.Endpoints;
import io.restassured.response.Response;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class UserAPI {

    public  static  Response createUser(Map<String, String> userData)
    {
        return given().spec(APIConfig.getRequestSpec()).
                formParams(userData).
                log().all().
                when().post(Endpoints.CREATE_USER);
    }

    public static Response getUserByEmail(String email) {
        return given()
                .spec(APIConfig.getRequestSpec())
                .queryParam("email", email)
                .when()
                .get(Endpoints.GET_USER_BY_EMAIL);
    }

    public static Response getAllProducts() {
        return given()
                .spec(APIConfig.getRequestSpec())
                .when()
                .get(Endpoints.GET_ALL_PRODUCTS_LIST);
    }
}
