package com.automationweb.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ElementUtils {

     public WebDriver driver;
    public ElementUtils(WebDriver driver){
        this.driver=driver;
    }


    public void clickOnhrefLink(String link) {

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

    public String generateRandomEmail()
    {
        return "test" + System.currentTimeMillis() + "@gmail.com";

        //Date date=new Date();
        //String randomEmailAddress= date.toString().replaceAll(" ", "").replaceAll("\\:","") + "@gmail.com";
       // return randomEmailAddress;
        //         Full code below
        //        String withoutSpace = date.toString().replaceAll(" ", "");
        //        System.out.println(withoutSpace)
        //        String withoutcolon= withoutSpace.replaceAll("\\:","");

    }

}
