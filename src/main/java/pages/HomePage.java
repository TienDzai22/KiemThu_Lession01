package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    private WebDriver driver;
    private By formAuthenticationLink = By.linkText("Form Authentication");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public LoginPage clickFormAuthentication() {
        driver.findElement(formAuthenticationLink).click();
        return new LoginPage(driver);
    }
    private By jsAlertLink = By.linkText("JavaScript Alerts");

    public AlertPage clickJavaScriptAlerts(){
        driver.findElement(jsAlertLink).click();
        return new AlertPage(driver);
    }
}