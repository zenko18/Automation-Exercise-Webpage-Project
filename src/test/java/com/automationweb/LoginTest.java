package com.automationweb;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends  BaseTest{


        @Test
        public void signUpToTheSite()
        {
           // loginPage.openLoginPage();
          //  String signUpForm = driver.findElement(By.className("signup-form")).getText();
           // Assert.assertEquals(signUpForm, "New User Signup!\nSignup");
        }
        @Test
        public void detailedSignUpToTheSite()
        {
            signUpPage.openSignUpPage();
            String signUpForm = driver.findElement(By.className("signup-form")).getText();
            Assert.assertEquals(signUpForm, "New User Signup!\nSignup");
            signUpPage.enterSignUpName();
            signUpPage.enterSignUpEmail();
            signUpPage.detailedSignupPage();

        }


    }



