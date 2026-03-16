package Lab4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Bai4_WaitForLoading {

    public static void main(String[] args) throws InterruptedException {

        System.setProperty("webdriver.chrome.driver","resources/chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/dynamic_loading/2");

        driver.findElement(By.id("save")).click();

        Thread.sleep(3000);

        String text = driver.findElement(By.id("loading")).getText();

        String[] lines = text.split("\n");

        System.out.println("First Name: " + lines[0]);
        System.out.println("Last Name: " + lines[1]);

        driver.quit();
    }
}