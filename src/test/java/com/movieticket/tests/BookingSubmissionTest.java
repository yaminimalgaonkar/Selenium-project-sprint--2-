
package com.movieticket.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BookingSubmissionTest extends BaseTest {

    String url = "https://www.fundootesters.com/TestersPlayground/ticket-booking";

    @Test
    public void verifyBookingSubmission() {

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

        // Locate Pay and book button
        WebElement bookButton = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.id("confirm-booking")));

        // Scroll button into view
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                bookButton);

        wait.until(ExpectedConditions.elementToBeClickable(bookButton));

        // Click button, with JavaScript fallback if intercepted
        try {
            bookButton.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].click();", bookButton);
        }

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
