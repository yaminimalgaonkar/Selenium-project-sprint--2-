package com.movieticket.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class BookingEndToEndTest extends BaseTest {

    String url = "https://www.fundootesters.com/TestersPlayground/ticket-booking";

    @Test
    public void verifyBookingPageNavigation() {

        driver.get(url);

        String currentURL = driver.getCurrentUrl();

        Assert.assertTrue(
            currentURL.contains("ticket-booking"),
            "Booking page navigation failed"
        );

        System.out.println("Booking page navigation successful");
    }
}
