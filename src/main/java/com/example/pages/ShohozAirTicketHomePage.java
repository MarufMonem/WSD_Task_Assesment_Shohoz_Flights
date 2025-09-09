package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/*
 * GoogleHomePage: opens google and navigates to Images section
 * Note: Google may show a cookies dialog in some regions which this simple example does not handle.
 */
public class ShohozAirTicketHomePage extends BasePage {

    @FindBy(xpath = "(//level[contains(text(),'Flying From')])")
    private WebElement fromCity;

    @FindBy(xpath = "(//level[contains(text(),'Flying To')])[1]")
    private WebElement tocity;

    @FindBy(xpath = "(//level[contains(text(),'Journey Date')])[1]/..")
    private WebElement dateOfJourney;

    @FindBy(xpath = "//level[contains(text(),'Traveler, Class')]")
    private WebElement travelerClass;

    @FindBy(xpath = "(//input[contains(@placeholder,'Leaving From')])[2]")
    private WebElement leavingFromInput;

    @FindBy(xpath = "(//input[contains(@placeholder,'Arrival To')])[2]")
    private WebElement arrivalToInput;

    @FindBy(xpath = "//span[normalize-space()='CGP, Chattogram, Bangladesh']")
    private WebElement chattogramOptionFromDropDown;

    @FindBy(xpath = "//span[contains(text(),'DAC')]")
    private WebElement dhakaOptionFromDropDown;

    @FindBy(xpath = "//p[contains(text(),'Air')]")
    private WebElement airOption;

    @FindBy(xpath = "//button[contains(text(),'Allow')]")
    private WebElement alertAllowBTN;


    @FindBy(xpath = "(//button[@type='button'][normalize-space()='Premium Economy'])")
    private WebElement premiumEconButton;


    @FindBy(xpath = "//div[contains(@class,'adult')]//input[contains(@value,'+')]")
    private WebElement adultIncreaseByOne;


    @FindBy(className = "react-datepicker__month-container")
    private WebElement datePickerModal;

    @FindBy(className = "react-datepicker__current-month")
    private WebElement monthNameAndYear;

    @FindBy(className = "Flight_dropdown_custom__dZwpY")
    private WebElement flighDetailsModal;

    @FindBy(xpath = "//button[contains(@class,'traveler_done_btn')]")
    private WebElement doneButton;

    @FindBy(xpath = "//button[contains(@class,'btn search_btn custom_btn ')]")
    private WebElement searchButton;

    public ShohozAirTicketHomePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }


    public void selectDate(String day) {
        WebElement dateElement = driver.findElement(By.xpath("//div[contains(@class,'react-datepicker__day') and text()='" + day + "']"));
        dateElement.click();
    }


    public void selectLocations(String from, String to) throws InterruptedException {
        fromCity.click();
        leavingFromInput.click();
        leavingFromInput.sendKeys(from);
        chattogramOptionFromDropDown.click();
        System.out.println("CTG Selected");
        Thread.sleep(1000);
//        tocity.click();
//        arrivalToInput.sendKeys(to);
////        dhakaOptionFromDropDown.click();
    }

    public boolean enterTime(String day, String month){
        dateOfJourney.click();
        utils.waitForVisibility(datePickerModal);
        String currentMonth = monthNameAndYear.getText();
        if (currentMonth.contains(month)){
            selectDate(day);
            return true;
        }else {
            System.out.println("Failed to match month");
            return false;
        }
    }

    public void flightDetails(){
        travelerClass.click();
        utils.waitForVisibility(flighDetailsModal);
        premiumEconButton.click();
        adultIncreaseByOne.click();
        doneButton.click();
    }

    public void search(){
        searchButton.click();
    }


    public void openAirTicketPage() {
        driver.get("https://www.shohoz.com/air-tickets");
        utils.waitForVisibility(airOption);
        utils.waitForVisibility(alertAllowBTN);
        alertAllowBTN.click();
    }


}
