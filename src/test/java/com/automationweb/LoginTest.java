package com.automationweb;

import com.automationweb.pages.ContactUsPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends SignUpTest{

    //Test Case 2: Login User with correct email and password
    @Test
    public void LoginToPageWithValidCredTest(){

        signUpPage.openLoginAndSignUpPage();
        Assert.assertEquals(driver.findElement(By.cssSelector("div.login-form>h2")).getText(), "Login to your account" );
        loginPage.enterLoginCredentials("sarita123@gmail.com","sarita123");
        Assert.assertEquals(driver.findElement(By.cssSelector("a[href='/logout']")).getText(), "Logout" );
    }

    //Test Case 3: Login User with incorrect email and password
    @Test
    public void LoginToPageWithInvalidCredTest(){

        signUpPage.openLoginAndSignUpPage();
        Assert.assertEquals(driver.findElement(By.cssSelector("div.login-form>h2")).getText(), "Login to your account" );
        loginPage.enterLoginCredentials("sarita123@gmail.com","sarita111");
        String WarningError = driver.findElement(By.cssSelector("div.login-form p")).getText();
        Assert.assertEquals(WarningError, "Your email or password is incorrect!");

    }

    //Test Case 4: Logout User
    @Test
    public void LogoutUserTest(){
        LoginToPageWithValidCredTest();
        Assert.assertEquals(driver.findElement(By.cssSelector("a[href='/logout']")).getText(), "Logout" );
        loginPage.clickOnLogout();
        Assert.assertEquals(driver.findElement(By.cssSelector("div.login-form>h2")).getText(), "Login to your account" );
    }

    //Test Case 6: Contact Us Form
    @Test
    public void ContactUsDetailTest(){

        contactUsPage.openAutomationExerciseWebsite();
        contactUsPage.clickOnContactUs();
        contactUsPage.fillContactUsDetails();
        Assert.assertEquals(driver.findElement(By.cssSelector("div.status.alert.alert-success")).getText(), "Success! Your details have been submitted successfully.");
        driver.findElement(By.cssSelector("i.fa.fa-angle-double-left")).click();
    }

    //Test Case 7: Verify Test Cases Page
    @Test
    public void TestCasesPageTest(){
        contactUsPage.openAutomationExerciseWebsite();
        driver.findElement(By.cssSelector("a[href='/test_cases']")).click();
        Assert.assertEquals(driver.findElement(By.cssSelector("h2.title.text-center > b")).getText(), "Test Cases");

    }

}
