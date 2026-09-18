package com.automationweb;

import com.automationweb.factory.FactoryDriver;
import com.automationweb.pages.ContactUsPage;
import com.automationweb.pages.LoginPage;
import com.automationweb.pages.SignUpPage;
import com.automationweb.utils.ElementUtils;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected WebDriver driver;
    protected ElementUtils element;
    protected SignUpPage signUpPage;
    protected LoginPage loginPage;
    protected ContactUsPage contactUsPage;

    @BeforeMethod
    public void setBrowser()
    {
        driver = FactoryDriver.launchBrowser();
        signUpPage = new SignUpPage(driver);
        loginPage = new LoginPage(driver);
        element = new ElementUtils(driver);
        contactUsPage = new ContactUsPage(driver);
    }

    @AfterMethod
    public void closeBrowser()
    {

        driver.quit();
    }
}
