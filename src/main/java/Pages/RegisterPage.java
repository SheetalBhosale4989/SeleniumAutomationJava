package Pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {
    private By firstNameInput = By.id("firstName");
    private By lastNameInput = By.id("lastName");
    private By emailInput = By.id("email");
    private By passwordInput = By.id("password");
    private By registerButton = By.cssSelector("button[type='submit']");
    private By welcomeElement = By.id("email_code");
    private By registerationMessage= By.xpath("//p[@class='instruction']");
    private By firstNameErrorMessage= By.xpath("//span[@id='input-error-firstName']");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void enterFirstName(String firstName) {
        type(firstNameInput, firstName);
    }

    public void enterLastName(String lastName) {
        type(lastNameInput, lastName);
    }

    public void enterEmail(String email) {
        type(emailInput, email);
    }

    public void enterPassword(String pwd) {
        type(passwordInput, pwd);
    }

    public void clickRegister() {
        click(registerButton);
    }

    public void enterFirstNameBlank()
    {
        pressTab(firstNameInput,"");
    }
    public String getRegistrationMessage()
    {
       return driver.findElement(registerationMessage).getText();
    }
    public String getFirstNameErrorMessage()
    {
        return driver.findElement(firstNameErrorMessage).getText();
    }
    public void waitForFirstNameErrorMessage()
    {
        waitVisible(firstNameErrorMessage);
    }
    public void enterPasswordBlank()
    {
        pressTab(passwordInput,"");
    }
    public void enterEmailidBlank()
    {
        pressTab(emailInput);
    }
    public void enterInvalidEmail(String email)
    {
        pressTab(emailInput,email);
    }
    public void checkMaxlengthFirstName(String firstname)
    {
        pressTab(firstNameInput,firstname);
    }
    public void checkMaxlengthLasttName(String lastname)
    {
        pressTab(lastNameInput,lastname);
    }
}
