package com.movieticket.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NegativeTestDemo {

    @Test
    public void verifyIncorrectWebsiteTitle() {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.fundootesters.com/TestersPlayground/ticket-booking");

        String actualTitle = driver.getTitle();

        System.out.println("Actual Website Title: " + actualTitle);

        Assert.assertEquals(
                actualTitle,
                "Incorrect Movie Website Title",
                "Intentional test failure demonstration"
        );

        driver.quit();
    }
}