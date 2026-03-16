package Lab3;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Bai3_LocatingElements {
    public static void main(String[] args) throws InterruptedException {

        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            // Mở trang login
            driver.get("https://the-internet.herokuapp.com/login");

            // 1. Tìm element bằng nhiều cách khác nhau
            WebElement usernameById = driver.findElement(By.id("username"));
            WebElement passwordByName = driver.findElement(By.name("password"));
            WebElement titleByTag = driver.findElement(By.tagName("h2"));
            WebElement loginBtnByClass = driver.findElement(By.className("radius"));
            WebElement formAuthLink = driver.findElement(By.linkText("Form Authentication"));
            WebElement linkByPartial = driver.findElement(By.partialLinkText("Form"));
            WebElement usernameByXpath = driver.findElement(By.xpath("//input[@id='username']"));
            WebElement passwordByCss = driver.findElement(By.cssSelector("#password"));

            // 2. In thông tin một số element
            System.out.println("Title: " + titleByTag.getText());
            System.out.println("Tag name cua username: " + usernameById.getTagName());
            System.out.println("Username displayed: " + usernameById.isDisplayed());
            System.out.println("Username enabled: " + usernameById.isEnabled());

            Dimension size = usernameById.getSize();
            System.out.println("Size cua username: " + size.width + " x " + size.height);

            // 3. Nhập dữ liệu vào form
            usernameById.clear();
            usernameById.sendKeys("tomsmith");

            passwordByName.clear();
            passwordByName.sendKeys("SuperSecretPassword!");

            // Ví dụ keyboard interaction
            // usernameById.sendKeys(Keys.chord(Keys.SHIFT, "vku"));

            // 4. Click nút Login
            loginBtnByClass.click();

            // 5. Lấy thông báo sau đăng nhập
            WebElement flashMessage = driver.findElement(By.id("flash"));
            System.out.println("Thong bao: " + flashMessage.getText());

            // 6. findElements(): lấy danh sách input trên trang
            List<WebElement> inputList = driver.findElements(By.tagName("input"));
            System.out.println("So luong the input: " + inputList.size());

            // 7. Ví dụ findElements với link
            List<WebElement> linkList = driver.findElements(By.tagName("a"));
            System.out.println("So luong the a: " + linkList.size());

            // 8. Demo ngoại lệ nếu sai id
            try {
                driver.findElement(By.id("sai_id"));
            } catch (Exception e) {
                System.out.println("Loi khi tim sai id: " + e.getClass().getSimpleName());
            }

        } finally {
            Thread.sleep(5000);
            driver.quit();
        }
    }
}