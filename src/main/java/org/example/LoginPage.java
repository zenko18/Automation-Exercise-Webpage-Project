package org.example;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class LoginPage {

    public  WebDriver driver;
    public  void launchBrowser(){

         driver = new ChromeDriver();
        driver.manage().window().maximize();

    }
        public void hrefLink(String link) {

        WebElement href = driver.findElement(By.xpath("//a[@href='/" + link + "']"));
        href.click();

        }

    public void radioButton(String link) {

        WebElement href = driver.findElement(By.cssSelector(""));
        href.click();

    }

    public void scrollToElement(WebElement element){

        Actions action = new Actions(driver);
        action.scrollToElement(element).perform();
    }

    public void randomEmail()
    {

    }



}

