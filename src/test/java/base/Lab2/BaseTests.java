package base.Lab2;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseTests {
    private WebDriver driver;

    public void setUp() {
        // 1. Chỉ đường dẫn đến file driver (Đảm bảo file này nằm trong thư mục resources)
        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");

        // 2. Khởi tạo driver
        driver = new ChromeDriver();

        // 3. Mở trang web
        driver.get("https://the-internet.herokuapp.com/");

        // 4. Chỉnh kích thước màn hình iPhone X (375x812)
        driver.manage().window().setSize(new Dimension(375, 812));

        // 5. In tiêu đề trang ra màn hình Console
        System.out.println("Tiêu đề trang là: " + driver.getTitle());

        // 6. Đóng trình duyệt
        driver.quit();
    }

    public static void main(String[] args) {
        BaseTests test = new BaseTests();
        test.setUp(); // <--- Kiểm tra kỹ xem có dấu ; ở đây chưa
    }
}