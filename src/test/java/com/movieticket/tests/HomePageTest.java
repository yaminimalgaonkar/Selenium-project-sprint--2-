package com.movieticket.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test(priority = 1)
    public void verifyWebsiteTitle() {

        driver.get("https://www.fundootesters.com/TestersPlayground/ticket-booking");

        String title = driver.getTitle();

        System.out.println("Website Title: " + title);

        Assert.assertTrue(title != null && !title.isEmpty(),
                "Website title should not be empty");

    }

    @Test(priority = 2)
    public void verifyWebsiteURL() {

        driver.get("https://www.fundootesters.com/TestersPlayground/ticket-booking");

        String currentURL = driver.getCurrentUrl();

        System.out.println("Current URL: " + currentURL);

        Assert.assertTrue(currentURL.contains("fundootesters"),
                "Website URL is incorrect");

    }
}