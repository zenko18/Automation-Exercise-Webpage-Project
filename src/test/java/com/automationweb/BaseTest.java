package com.automationweb;

import com.automationweb.factory.FactoryDriver;
import com.automationweb.pages.SignUpPage;
import com.automationweb.utils.ElementUtils;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected WebDriver driver;
    protected ElementUtils elementUtils;
    protected SignUpPage signUpPage;


    @BeforeMethod
    public void setBrowser()
    {
        // driver = FactoryDriver.launchBrowser();
            signUpPage = new SignUpPage(driver);
    }

    @AfterMethod
    public void closeBrowser()
    {

        driver.quit();
    }
}
