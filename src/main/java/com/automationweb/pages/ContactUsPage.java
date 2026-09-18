package com.automationweb.pages;

import com.automationweb.utils.ElementUtils;
import org.apache.xmlbeans.impl.schema.ElementFactory;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

import static com.automationweb.factory.FactoryDriver.driver;

public class ContactUsPage {

    WebDriver driver;
    ElementUtils element;
    public ContactUsPage(WebDriver driver) {
        this.driver = driver;
        this.element = new ElementUtils(driver);
    }

    public void openAutomationExerciseWebsite()
    {
        driver.get("https://automationexercise.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.findElement(By.cssSelector("button[aria-label='Consent']")).click();
    }

    public void clickOnContactUs()
    {
        driver.findElement(By.cssSelector("a[href='/contact_us']")).click(); // Contact us
    }

    public void fillContactUsDetails()
    {
        driver.findElement(By.cssSelector("input[data-qa='name']")).sendKeys("Joe");
        driver.findElement(By.cssSelector("input[data-qa='email']")).sendKeys("sarita123@gmail.com");
        driver.findElement(By.cssSelector("input[data-qa='subject']")).sendKeys("Regarding test cases");
        driver.findElement(By.cssSelector("textarea[data-qa='message']")).sendKeys("need more test cases");
        driver.findElement(By.cssSelector("input[name='upload_file']")).sendKeys("/Users/annu/Documents/Dummy.pages");
        driver.findElement(By.cssSelector("input[data-qa='submit-button']")).click();

        String AlertText = driver.switchTo().alert().getText();
        if(AlertText.equals("Press OK to proceed!")) {
            driver.switchTo().alert().accept();
        }

    }


}
