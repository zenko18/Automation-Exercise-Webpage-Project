package com.automationweb.database;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class UserRegistrationTest {
  //  @Test
    public void testUserRegistration() throws Exception {// --- 1. SELENIUM WORK: Fill out form on the browser ---
        WebDriver driver = new ChromeDriver();
        driver.get("https://example.com/register");

        driver.findElement(By.id("username")).sendKeys("testuser123");
        driver.findElement(By.id("email")).sendKeys("test@example.com");
        driver.findElement(By.id("submit-btn")).click();

        driver.quit();

// --- 2. JDBC WORK: Connect to Database and Verify ---
// Connection URL string format: jdbc:mysql://[host]:[port]/[database_name]
        String dbUrl = "jdbc:mysql://localhost:3306/my_test_db";
        String dbUser = "root";
        String dbPassword = "password123";

// Open connection to the database
        Connection connection = DriverManager.getConnection(dbUrl, dbUser, dbPassword);
        Statement statement = connection.createStatement();

      
// Write your standard SQL query
        String sqlQuery = "SELECT email FROM users WHERE username = 'testuser123'";
        ResultSet resultSet = statement.executeQuery(sqlQuery);

// Assert/Verify the data exists and is correct
        if (resultSet.next()) {
            String actualEmail = resultSet.getString("email");
          //  Assert.assertEquals(actualEmail, "test@example.com", "Database email does not match UI input!");
        } else {
          //  Assert.fail("User was not saved in the database!");
        }

// Close database connections safely
        resultSet.close();
        statement.close();
        connection.close();
    }
}
