package automatization.drivers;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverFactory {

    public static WebDriver createDriver() {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

// Разворачиваем окно браузера на весь экран
        driver.manage().window().maximize();

        return driver;
    }
}