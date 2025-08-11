package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import Helper.ReadExcel;
import org.openqa.selenium.WebElement;

import java.io.IOException;

public class ReservationPage {

    private WebDriver driver;
    public ReservationPage(WebDriver driver){
        this.driver = driver;
    }
    JavascriptExecutor js;

    private By searchBar = By.id(":rh:");
    private By checkInoutDatesField = By.xpath("//button[@data-testid='searchbox-dates-container']");
    private By checkInDate = By.xpath("//span[@aria-label='We 1 October 2025']");
    private By nextMonthbtn = By.xpath("//button[@aria-label='Next month']");
    private By checkOutDate = By.xpath("//span[@aria-label='Tu 14 October 2025']");
    private By searchBtn = By.xpath("//button[@type='submit']");
    private By TolipHotelAlex = By.xpath("//div[text()='Tolip Hotel Alexandria']");
    private By seeAvailabilityBtn = By.xpath("(//div[@data-testid='title' and text()='Tolip Hotel Alexandria']/following::a[@data-testid='availability-cta-btn'][1]/@href");
    private By closepopupbutton = By.xpath("//button[@aria-label='Dismiss sign-in info.']");
    public String gotoHotel() throws IOException, InterruptedException {
        js = (JavascriptExecutor) driver;
        driver.findElement(searchBar).sendKeys(Helper.ReadExcel.ReadExcelfnc(0));
        driver.findElement(checkInoutDatesField).click();
        driver.findElement(nextMonthbtn).click();
        driver.findElement(nextMonthbtn).click();
        driver.findElement(checkInDate).click();
        driver.findElement(checkOutDate).click();
        driver.findElement(searchBtn).click();
        WebElement Hotel = driver.findElement(TolipHotelAlex);
        js.executeScript("arguments[0].scrollIntoView(true);", Hotel);
        return Hotel.getText();

    }


    public DetailsPage checkBookingDetails () throws IOException, InterruptedException {
        js = (JavascriptExecutor) driver;
        driver.findElement(searchBar).sendKeys(Helper.ReadExcel.ReadExcelfnc(0));
        driver.findElement(checkInoutDatesField).click();
        driver.findElement(nextMonthbtn).click();
        driver.findElement(nextMonthbtn).click();
        driver.findElement(checkInDate).click();
        driver.findElement(checkOutDate).click();
        driver.findElement(searchBtn).click();
        Thread.sleep(4000);
        if (driver.findElement(closepopupbutton).isDisplayed()){
            driver.findElement(closepopupbutton).click();
        }
        WebElement Hotel = driver.findElement(TolipHotelAlex);
        js.executeScript("arguments[0].scrollIntoView(true);", Hotel);
        driver.findElement(seeAvailabilityBtn).click();
        return new DetailsPage(driver);



    }
}

