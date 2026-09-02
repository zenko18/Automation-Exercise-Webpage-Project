package com.apitests;

import com.automationweb.api.models.DeleteUserAPI;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class DeleteDataTest {

    public DeleteUserAPI deleteAPI;

    @Parameters({"emailID", "password"})
    @Test
    public void deleteUserAccount(String email, String password){
        deleteAPI = new DeleteUserAPI();
       Response res = deleteAPI.deleteUserAccountAPI(email, password);
       res.prettyPrint();

       Assert.assertEquals(res.jsonPath().getInt("responseCode"), 200, "Incorrect HTTP status code");
       Assert.assertEquals(res.jsonPath().getString("message"), "Account deleted!", "message is wrong");


    }
}
