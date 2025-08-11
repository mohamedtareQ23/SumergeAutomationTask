package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DetailsPage {
    private WebDriver driver;
    public DetailsPage(WebDriver driver){
        this.driver = driver;
    }
    private By reserveBtn = By.xpath("//button[@id='hp_book_now_button']");
    public void confirm_reservation (){
        driver.findElement(reserveBtn).click();
    }

}
