import Pages.HomePage;
import Pages.LoginPage;
import Pages.RegisterPage;
import base.ExcelFunctions;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

public class RegisterTest extends BaseTest {
    @DataProvider(name = "Test1")
    public Object[][] getDataFromExcel() throws Exception {
        int rowsToSelect[] = {1};
        return ExcelFunctions.getSpecificRows("Registration.xlsx", "Sheet1", rowsToSelect);
    }

    //TODO give priority

    @Test(dataProvider = "Test1",priority = 0)
    public void testRegisterSuccess(String firstname, String lastname, String emailid, String pwd) {

        HomePage homePage = new HomePage(driver);
        homePage.goTo("");
        homePage.clickLogin();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickSignup();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        RegisterPage signup = new RegisterPage(driver);
        signup.enterFirstName(firstname);
        signup.enterLastName(lastname);
        signup.enterEmail(emailid);
        signup.enterPassword(pwd);
        signup.clickRegister();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        String RegistrationConfirmation= signup.getRegistrationMessage();
        Assert.assertTrue(RegistrationConfirmation.contains("An email with instructions to verify your email address has been sent to your address"), RegistrationConfirmation);

    }

    @Test(priority = 1)
    public void testFirstNameBlank() {
        HomePage homePage = new HomePage(driver);
        homePage.goTo("");
        homePage.clickLogin();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickSignup();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        RegisterPage signup = new RegisterPage(driver);
        signup.enterFirstNameBlank();
        signup.waitForFirstNameErrorMessage();
        signup.waitVisible(By.xpath("//span[@id='input-error-firstName']"));

        String message = driver.findElement(By.xpath("//span[@id='input-error-firstName']")).getText();
        System.out.println("error " + message);
        Assert.assertEquals(message, "Please specify this field.");
    }

    @Test(priority = 2)
    public void testEmailBlank() {
        HomePage homePage = new HomePage(driver);
        homePage.goTo("");
        homePage.clickLogin();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickSignup();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        RegisterPage signup = new RegisterPage(driver);
        signup.enterFirstName("Abc");
        signup.enterEmailidBlank();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        String message = driver.findElement(By.xpath("//span[@id='input-error-email']")).getText();
        System.out.println("error " + message);
        Assert.assertEquals(message, "Please specify this field.");
    }

    @DataProvider(name = "Test4")
    public Object[][] getDataForTest4() throws Exception {
        int rowsToSelect[] = {2};
        return ExcelFunctions.getSpecificRows("Registration.xlsx", "Sheet1", rowsToSelect);
    }

    @Test(dataProvider = "Test4",priority = 3)
    public void testInvalidEmail(String firstname, String lastname, String emailid) {
        HomePage homePage = new HomePage(driver);
        homePage.goTo("");
        homePage.clickLogin();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        LoginPage loginPage = new LoginPage(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        loginPage.clickSignup();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        RegisterPage signup = new RegisterPage(driver);
        signup.enterFirstName(firstname);
        signup.enterLastName(lastname);
        signup.enterInvalidEmail(emailid);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        String message = driver.findElement(By.xpath("//span[@id='input-error-email']")).getText();
        System.out.println("error " + message);
        Assert.assertEquals(message, "Invalid email address.");
    }

    @Test(priority = 3)
    public void testPasswordBlank() {
        HomePage homePage = new HomePage(driver);
        homePage.goTo("");
        homePage.clickLogin();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickSignup();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        RegisterPage signup = new RegisterPage(driver);
        signup.enterFirstName("Abc");
        signup.enterEmail("abc@g.com");
        signup.enterPasswordBlank();
        signup.waitVisible(By.xpath("//span[@data-kc-msg='invalidPasswordMinLengthMessage']"));
        String message = driver.findElement(By.xpath("//span[@data-kc-msg='invalidPasswordMinLengthMessage']")).getText();
        System.out.println("error " + message);
        message = message + driver.findElement(By.xpath("//span[@data-kc-msg='error-user-attribute-required']")).getText();
        System.out.println("error " + message);
        Assert.assertEquals(message, "Invalid password: minimum length 8.Please specify this field.");
    }

    @DataProvider(name = "Test5")
    public Object[][] getDataForTest5() throws Exception {
        int rowsToSelect[] = {3};
        return ExcelFunctions.getSpecificRows("Registration.xlsx", "Sheet1", rowsToSelect);
    }

    @Test(dataProvider = "Test5",priority = 4)
    public void verifyPasswordLength(String firstname, String lastname, String emailid, String pwd) {
        HomePage homePage = new HomePage(driver);
        homePage.goTo("");
        homePage.clickLogin();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickSignup();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        RegisterPage signup = new RegisterPage(driver);
        signup.enterFirstName(firstname);

        signup.enterLastName(lastname);
        signup.enterEmail(emailid);
        signup.enterPassword(pwd);
        signup.clickRegister();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        String message = driver.findElement(By.xpath("//span[@id='input-error-password']")).getText();
        System.out.println("error " + message);
        Assert.assertEquals(message, "Your password is too weak. Please try with at least 8 characters, including letters, numbers, and special characters");
    }

    @DataProvider(name = "Test6")
    public Object[][] getDataForTest6() throws Exception {
        int rowsToSelect[] = {4};
        return ExcelFunctions.getSpecificRows("Registration.xlsx", "Sheet1", rowsToSelect);
    }

    @Test(dataProvider = "Test6",priority = 5)
    public void testExistingUser(String firstname, String lastname, String emailid, String pwd) {
        HomePage homePage = new HomePage(driver);
        homePage.goTo("");
        homePage.clickLogin();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickSignup();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        RegisterPage signup = new RegisterPage(driver);
        signup.enterFirstName(firstname);
        signup.enterLastName(lastname);
        signup.enterEmail(emailid);
        signup.enterPassword(pwd);
        signup.clickRegister();
        signup.waitVisible(By.xpath("//span[@id='input-error-email']"));
        String message = driver.findElement(By.xpath("//span[@id='input-error-email']")).getText();
        System.out.println("error " + message);
        Assert.assertEquals(message, "An account already exists with this email. Please login instead.");
    }

    @DataProvider(name = "Test7")
    public Object[][] getDataForTest7() throws Exception {
        int rowsToSelect[] = {5};
        return ExcelFunctions.getSpecificRows("Registration.xlsx", "Sheet1", rowsToSelect);
    }

    @Test(dataProvider = "Test7",priority = 6)
    public void checkMaxLimitForFirstName(String firstname) {
        HomePage homePage = new HomePage(driver);
        homePage.goTo("");
        homePage.clickLogin();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickSignup();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        RegisterPage signup = new RegisterPage(driver);
        signup.checkMaxlengthFirstName(firstname);
        signup.waitVisible(By.xpath("//span[@id='input-error-firstName']"));
        String message = driver.findElement(By.xpath("//span[@id='input-error-firstName']")).getText();
        System.out.println("error " + message);
        Assert.assertEquals(message, "Maximal length is 50.");
    }

    @DataProvider(name = "Test8")
    public Object[][] getDataForTest8() throws Exception {
        int rowsToSelect[] = {6};
        return ExcelFunctions.getSpecificRows("Registration.xlsx", "Sheet1", rowsToSelect);
    }

    @Test(dataProvider = "Test8",priority = 7)
    public void checkMaxLimitForLastName(String firstname, String lastname) {
        HomePage homePage = new HomePage(driver);
        homePage.goTo("");
        homePage.clickLogin();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickSignup();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        RegisterPage signup = new RegisterPage(driver);
        signup.enterFirstName(firstname);
        signup.checkMaxlengthLasttName(lastname);
        signup.waitVisible(By.xpath("//span[@id='input-error-lastName']"));
        String message = driver.findElement(By.xpath("//span[@id='input-error-lastName']")).getText();
        System.out.println("error " + message);
        Assert.assertEquals(message, "Maximal length is 50.");
    }

    //Out of scope
    //Last name is not mandatory field. Test can be performed to check if this functionality is working correctly.
    //Special characters in input fields. Currently, I don't have understanding of application specifications. Hence, omitted
    //Sql injection
    //Verify email and retry = as this is production environment, it is not possible to simulate this functionality
    //Two-factor authentication and resend- as this is production environment, it is not possible to simulate two-factor authentication
}
