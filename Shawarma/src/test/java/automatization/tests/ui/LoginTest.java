package automatization.tests.ui;

import automatization.Pages.LoginPage;
import automatization.drivers.DriverFactory;
import org.junit.jupiter.api.*;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginTest {
    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        driver = DriverFactory.createDriver();
    }

    @Test
    public void loginTest() {
        driver.get("https://shawarma.threadqa.ru/login");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.autorization("owner", "owner123");
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement pageTitle=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1")));
        Assertions.assertEquals(pageTitle.getText(), "SHAWARMA\n" +
                "QUEST");
    }

    @Test
    public void erorTest() {
        driver.get("https://shawarma.threadqa.ru/login");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.autorization("own", "user");
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginPage.gerPop_Up()));
        Assertions.assertEquals(loginPage.readPop_up(), "Invalid username or password");
    }

    @Test
    public void spaceInFields() {
        driver.get("https://shawarma.threadqa.ru/login");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.autorization("   ", "   ");
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginPage.gerPop_Up()));
        Assertions.assertEquals(loginPage.readPop_up(), "One or more fields are invalid (username: Username is required, password: Password is required)");
    }
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
