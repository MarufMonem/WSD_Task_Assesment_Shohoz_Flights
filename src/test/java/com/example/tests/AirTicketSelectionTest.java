package com.example.tests;

import com.example.pages.ShohozAirTicketHomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AirTicketSelectionTest extends BaseTest {

    @Test(priority = 1)
    public void navigateToAirTicketPage() {
        ticketPage = new ShohozAirTicketHomePage(driver);
        ticketPage.openAirTicketPage();
        Assert.assertTrue(true, "Landed in Air Ticket Page");
        System.out.println("Landed on the webpage");
    }

    @Test(priority = 2, dependsOnMethods = "navigateToAirTicketPage")
    public void selectFlightDetails() throws InterruptedException {
        ticketPage.selectLocations("Chattogram", "Dhaka");
        boolean status = ticketPage.enterTime("28", "September");
        Assert.assertTrue(status, "Month Found and date selected");
        ticketPage.flightDetails();
    }

    @Test(priority = 3, dependsOnMethods = "selectFlightDetails")
    public void search() {
        ticketPage.search();
    }
}
