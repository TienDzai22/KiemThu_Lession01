package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AlertPage {

    private WebDriver driver;

    private By jsAlertButton = By.xpath("//button[text()='Click for JS Alert']");
    private By jsConfirmButton = By.xpath("//button[text()='Click for JS Confirm']");
    private By jsPromptButton = By.xpath("//button[text()='Click for JS Prompt']");
    private By result = By.id("result");

    public AlertPage(WebDriver driver){
        this.driver = driver;
    }

    public void clickJSAlert(){
        driver.findElement(jsAlertButton).click();
    }

    public void clickJSConfirm(){
        driver.findElement(jsConfirmButton).click();
    }

    public void clickJSPrompt(){
        driver.findElement(jsPromptButton).click();
    }

    public void acceptAlert(){
        Alert alert = driver.switchTo().alert();
        alert.accept();
    }

    public void dismissAlert(){
        Alert alert = driver.switchTo().alert();
        alert.dismiss();
    }

    public void enterText(String text){
        Alert alert = driver.switchTo().alert();
        alert.sendKeys(text);
        alert.accept();
    }

    public String getResult(){
        return driver.findElement(result).getText();
    }
}