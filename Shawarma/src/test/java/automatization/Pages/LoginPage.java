package automatization.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
private By usernameField = By.xpath("//input[@data-testid='login-username']");
private By passwordField = By.xpath("//input[@data-testid='login-password']");
private By autorizationButton = By.xpath("//button[text()='PRESS START']");
//private By erorPop_up = By.xpath("//div[text()='Invalid username or password']");
//private By erorPop_up2 = By.xpath("//div[text()='One or more fields are invalid (username: Username is required, password: Password is required)']");
private By erorPop_up2 = By.xpath("//div[@role='status']");
private WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }


    public void autorization(String username, String password) {
        driver.findElement(usernameField).sendKeys(username);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(autorizationButton).click();
    }

    public String readPop_up() {
        String data = driver.findElement(erorPop_up2).getText();
        return data;
    }
    public By gerPop_Up(){
        return erorPop_up2;
    }

}
