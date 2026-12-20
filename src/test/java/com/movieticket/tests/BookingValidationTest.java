package com.movieticket.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class BookingValidationTest extends BaseTest {

    @DataProvider(name = "seatData")
    public Object[][] getSeatData() {

        return new Object[][] {
            {"A1"},
            {"A2"},
            {"B1"},
            {"B2"}
        };
    }

    @Test(dataProvider = "seatData", priority = 1)
    public void verifySeatData(String seat) {

        System.out.println("Testing seat: " + seat);

        Assert.assertNotNull(seat);

        Assert.assertTrue(
                seat.length() > 0,
                "Seat information should not be empty"
        );
    
}
    @Test(priority = 2)
    public void verifyWebsiteTitle() {

        driver.get(
            "https://www.fundootesters.com/TestersPlayground/ticket-booking"
        );

        String title = driver.getTitle();

        Assert.assertNotNull(title);

        Assert.assertFalse(title.isEmpty());

        System.out.println("Website title verified: " + title);
    }
   
    }
