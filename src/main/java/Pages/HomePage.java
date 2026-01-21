package Pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private By Login = By.linkText("Log in");
    public HomePage(WebDriver driver) {
        super(driver);
    }
    public void clickLogin() {
        click(Login);
    }

}
