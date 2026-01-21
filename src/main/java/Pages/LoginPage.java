package Pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {
    private By EmailId = By.id("username");
    private By rememberMe = By.id("rememberMe");
    private By login = By.id("kc-login");
    private By SignUpLink = By.linkText("Sign Up For Free");
    private By password = By.id("password");

    public LoginPage(WebDriver driver) {
        super(driver);
    }


    public void enterEmail(String Emailid) {
        type(EmailId, Emailid);
    }
    public void enterPassword(String Password){type(password,Password);}

    public void checkRememberMe() {
        click(rememberMe);
    }

    public void clickLogin() {
        click(login);
    }

    public void clickSignup() {
        click(SignUpLink);
    }
public void waitforPasswordVisible()
{
    wait.until(ExpectedConditions.visibilityOfElementLocated(password));
}
    public void waitforEmailVisible()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(EmailId));
    }
    public boolean isLoginSuccessful() {
        try {
            waitVisible(EmailId);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}

