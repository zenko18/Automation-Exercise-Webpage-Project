package com.automationweb.pages;

import com.automationweb.utils.ElementUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.time.Duration;

public class LoginPage {

    WebDriver driver;
    ElementUtils element;
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.element = new ElementUtils(driver);
    }

    public void clickOnLogin()
    {
        driver.get("https://automationexercise.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.findElement(By.cssSelector("button[aria-label='Consent']")).click();
        element.clickOnhrefLink("login");

    }

    public void enterLoginCredentials(String email, String password)
    {
        WebElement LoginText = driver.findElement(By.cssSelector("div.login-form > h2"));
        driver.findElement((By.cssSelector("input[type='email'][data-qa='login-email']"))).sendKeys(email);
        driver.findElement((By.cssSelector("input[data-qa='login-password']"))).sendKeys(password);
        driver.findElement((By.cssSelector("button[data-qa='login-button']"))).click();

    }
    public void clickOnLogout()
    {
        driver.findElement(By.cssSelector("a[href='/logout']")).click();
    }

    public void contactUsPage()
    {
        driver.findElement(By.cssSelector("a[href='/contact_us']")).click(); // Contact us
    }

}
