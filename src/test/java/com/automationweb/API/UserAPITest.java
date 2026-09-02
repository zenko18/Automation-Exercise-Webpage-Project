package com.automationweb.API;

import com.automationweb.api.models.UserAPI;
import com.automationweb.utils.ExcelUtils;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.Map;

public class UserAPITest {

    @DataProvider(name="userData")
    public static Object[][] getUSerData() throws IOException {
        String filepath = System.getProperty("user.dir")+ "/AutomationExercise_UserData.xlsx";
        Object[][] allUsers= ExcelUtils.getExcelData(filepath, "Users");
        String requiredName = "Carol Test";
        for (Object[] row : allUsers)
        {
            Map<String, String> userData = (Map<String, String>) row[0];
            if (requiredName.equalsIgnoreCase(
                    userData.get("name"))) {

                return new Object[][] {
                        {userData}
                };
            }
        }

        throw new IllegalArgumentException(
                "User not found in Excel: " + requiredName);
    }

    @Test(dataProvider = "userData")
    public void createUserTest(Map<String, String> userData) {

        System.out.println("Creating user: " + userData.get("name"));
        System.out.println("Email: " + userData.get("email"));

        Response response = UserAPI.createUser(userData);
        response.prettyPrint();
        Assert.assertEquals(response.getStatusCode(), 200, "Incorrect HTTP status code");

        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 201, "Incorrect responseCode in JSON");

        Assert.assertEquals(response.jsonPath().getString("message"), "User created!", "Incorrect response message");
    }


        }


