package TestCases;
import Pages.DetailsPage;
import Pages.ReservationPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.io.IOException;
import java.time.Duration;

public class CorrectDates {
    public WebDriver driver;
    private ReservationPage resrvpage;
    private DetailsPage detailsPage;
    @BeforeTest
    public void initiate ()
    {
        driver = new ChromeDriver();
        driver.get("https://www.booking.com ");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();
        resrvpage = new ReservationPage(driver);
    }

    @Test
    public void checkDates() throws IOException, InterruptedException {
       detailsPage = resrvpage.checkBookingDetails();
       detailsPage.confirm_reservation();


    }
    @AfterTest
    public void Teardown(){
        driver.quit();
    }
}
