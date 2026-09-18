package com.automationweb;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SignUpTest extends  BaseTest{

        //Test Case 1: Register User
        @Test
        public void detailedSignUpToTheSite() {
            signUpPage.openLoginAndSignUpPage();
            String signUpForm = driver.findElement(By.className("signup-form")).getText();
            Assert.assertEquals(signUpForm, "New User Signup!\nSignup");
            signUpPage.enterSignUpName();
            signUpPage.enterSignUpEmail();
            signUpPage.detailedSignupPage();

        }
        //Test Case 5: Register User with existing email
        @Test
        public void registerUSerWithExistingEmail() {
            signUpPage.openLoginAndSignUpPage();
            String signUpForm = driver.findElement(By.className("signup-form")).getText();
            Assert.assertEquals(signUpForm, "New User Signup!\nSignup");
            driver.findElement(By.cssSelector("[data-qa=signup-name]")).sendKeys("sarita");
            driver.findElement(By.cssSelector("[data-qa=signup-email]")).sendKeys("sarita123@gmail.com");
            driver.findElement(By.cssSelector("[data-qa=signup-button]")).submit();
            Assert.assertEquals(driver.findElement(By.cssSelector("div.signup-form p")).getText(), "Email Address already exist!");

        }


    }



