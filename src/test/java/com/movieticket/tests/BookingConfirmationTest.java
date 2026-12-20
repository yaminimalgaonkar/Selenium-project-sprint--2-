package com.movieticket.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BookingConfirmationTest extends BaseTest {

    String url = "https://www.fundootesters.com/TestersPlayground/ticket-booking";

    @Test
    public void verifyBookingConfirmation() {

        driver.get(url);

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        // Select showtime
        WebElement showtime = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//*[normalize-space()='10:30 AM']")));
        showtime.click();

        // Select seat A1
        WebElement seatA1 = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("[data-testid='seat-A1']")));
        seatA1.click();

        // Click Pay and book
        WebElement bookButton = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.id("confirm-booking")));

        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].scrollIntoView({block: 'center'});",
                        bookButton);

        wait.until(ExpectedConditions.elementToBeClickable(bookButton));
        bookButton.click();

        // Verify booking confirmation
        WebElement confirmation = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("booking-confirmation")));

        String message = confirmation.getText();

        System.out.println("Booking Confirmation: " + message);

        Assert.assertTrue(
                message.contains("Booked. Reference"),
                "Booking confirmation was not displayed");
    }
}