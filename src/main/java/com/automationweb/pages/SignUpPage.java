package com.automationweb.pages;
import com.automationweb.utils.ElementUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.*;

import java.time.Duration;
import java.util.List;

public class SignUpPage {

    ElementUtils elementUtils;
    WebDriver driver;


    public SignUpPage(WebDriver driver){
        this.driver = driver;
        this.elementUtils= new ElementUtils(driver);
    }

    public void openSignUpPage()
    {
        driver.get("https://automationexercise.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.findElement(By.cssSelector("button[aria-label='Consent']")).click();
        elementUtils.clickOnhrefLink("login");
    }

    public void enterSignUpName()
    {
        driver.findElement(By.cssSelector("[data-qa=signup-name]")).sendKeys("Joe");

    }
    public void enterSignUpEmail()
    {
        driver.findElement(By.cssSelector("[data-qa=signup-email]")).sendKeys(elementUtils.generateRandomEmail());
        driver.findElement(By.cssSelector("[data-qa=signup-button]")).submit();

    }

    public void detailedSignupPage()
    {
            String accountInfo = driver.findElement(By.xpath("//b[text()='Enter Account Information']")).getText();
            Assert.assertEquals(accountInfo, "Enter Account Information");
            driver.findElement(By.xpath("//label[text()='Title']"));
            //Mrs.
            String title ="Mrs";
            if (title.equalsIgnoreCase("Mr")) {
                driver.findElement(By.id("id_gender1")).click();
            } else if (title.equalsIgnoreCase("Mrs")) {
                driver.findElement(By.id("id_gender2")).click();
            }

            Boolean emailBox = driver.findElement(By.cssSelector("input#email")).isEnabled();
            if(emailBox==true)
            {
                System.out.println("Email field is Enabled to edit");
                driver.findElement(By.cssSelector("input#email")).sendKeys("Joe123@gmail.com");
            }
            System.out.print("Email field is disabled and value is - ");
            System.out.println(driver.findElement(By.cssSelector("input#email")).getAttribute("value"));

            //Password
            driver.findElement(By.cssSelector("input#password")).sendKeys("JoeJoe556677");

            //Date Of Birth
            WebElement daysDropdown = driver.findElement(By.cssSelector("select#days"));
            Select days = new Select(daysDropdown);
            days.selectByVisibleText("18");
            List<WebElement> daylist = days.getOptions();
            System.out.print("Here are list of days - " + daylist);

            //Months of Birth
            WebElement monthsDropdown = driver.findElement(By.cssSelector("select#months"));
            Select months = new Select(monthsDropdown);
            months.selectByVisibleText("November");
            List<WebElement> monthsList = months.getOptions();
            System.out.println("Here are list of months - " + monthsList);

            //Year of Birth
            WebElement yearsDropdown = driver.findElement(By.cssSelector("select#years"));
            Select years = new Select(yearsDropdown);
            years.selectByVisibleText("1998");

            //Scroll to FirstName
            elementUtils.scrollToElement(driver.findElement(By.xpath("//label[text()='First name ']")));

            //driver.findElement(By.cssSelector("[data-qa=signup-button]")).submit();

    }


}
