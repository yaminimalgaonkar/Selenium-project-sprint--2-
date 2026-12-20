package com.movieticket.tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ShowtimeTest extends BaseTest {

    String url = "https://www.fundootesters.com/TestersPlayground/ticket-booking";

    @Test(priority = 1)
    public void verifyShowtimeOptions() {

        driver.get(url);

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[normalize-space()='10:30 AM']")));

        String[] times = {
            "10:30 AM", "02:15 PM",
            "06:45 PM", "10:00 PM"
        };

        for (String time : times) {

            List<WebElement> elements = driver.findElements(
                By.xpath("//*[normalize-space()='" + time + "']"));

            Assert.assertFalse(elements.isEmpty(),
                    time + " should be displayed");

            System.out.println("Showtime available: " + time);
        }
    }

    @Test(priority = 2)
    public void selectShowtime() {

        driver.get(url);

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        WebElement showtime = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//*[normalize-space()='10:30 AM']")));

        showtime.click();

        System.out.println("10:30 AM showtime clicked successfully");
    }
}
