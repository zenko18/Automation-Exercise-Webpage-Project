package com.automationweb.api.models;

import com.automationweb.api.config.APIConfig;
import com.automationweb.api.config.Endpoints;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class ProductAPI {

    public Response searchProduct(){

        Response res = given().spec(APIConfig.getRequestSpec()).body("search_product=H&M").log().all().
                when().post(Endpoints.SEARCH_PRODUCT);
        return res;

    }

    public Response searchProductWithoutSearchParameterMain(){

        //Search Product without search_product parameter
        Response res = given().spec(APIConfig.getRequestSpec()).log().all().
                when().post(Endpoints.SEARCH_PRODUCT);
        return  res;

    }
}
