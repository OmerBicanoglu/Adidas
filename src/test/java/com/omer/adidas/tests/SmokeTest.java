package com.omer.adidas.tests;

import com.omer.adidas.Page.HomePage;
import com.omer.adidas.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

    public class SmokeTest extends BaseTest{

        @Test
        public void openHomePage(){
            HomePage homePage = new HomePage(driver);

            homePage.open();

            Assert.assertTrue(driver.getTitle().toLowerCase().contains("store"));
        }

    }

