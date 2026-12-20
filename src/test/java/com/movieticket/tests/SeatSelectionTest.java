package com.movieticket.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SeatSelectionTest extends BaseTest {

    String url = "https://www.fundootesters.com/TestersPlayground/ticket-booking";

    @Test
    public void verifySeatSelection() {

        driver.get(url);

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        // Select showtime first
        WebElement showtime = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//*[normalize-space()='10:30 AM']")));

        showtime.click();

        // Select seat A1
        WebElement seatA1 = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("[data-testid='seat-A1']")));

        seatA1.click();

        // Verify seat is selected
        Assert.assertEquals(
                seatA1.getAttribute("aria-pressed"),
                "true",
                "Seat A1 was not selected");

        System.out.println("Seat A1 selected successfully");
    }
}