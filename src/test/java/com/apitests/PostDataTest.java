package com.apitests;

import com.automationweb.api.config.APIConfig;
import com.automationweb.api.config.Endpoints;
import com.automationweb.api.models.ProductAPI;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class PostDataTest {
    public ProductAPI searchProduct;
    public ProductAPI searchProductWithoutParam;

    @Test
    public void postRequest(){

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
                .formParam("mobile_number", "07111111111").when().post(Endpoints.CREATE_USER);

        int statuscode =  res.getStatusCode();
        String body= res.getBody().asString();
        System.out.println(body);
        Assert.assertEquals(statuscode , 200, "Failed");

    }

    @Test
    public void postSearchProduct(Response res){

        searchProduct = new ProductAPI();
        searchProduct.searchProduct();
//        Response res = given().spec(APIConfig.getRequestSpec()).formParam("search_product", "Polo").log().all().
//                when().post(Endpoints.SEARCH_PRODUCT);
        String searchProductBody = res.body().asString();
        System.out.println(searchProductBody);
        Assert.assertEquals(res.getStatusCode() , 200, "Failed");

    }

    @Test
    public void searchProductWithoutSearchParameter(Response res){

        searchProductWithoutParam = new ProductAPI();
        searchProductWithoutParam.searchProductWithoutSearchParameterMain();
        //Search Product without search_product parameter
        String searchProductBody = res.body().asString();
        System.out.println(searchProductBody);
        Assert.assertEquals(res.getStatusCode() , 200, "Failed");

    }
}
