import Pages.HomePage;
import Pages.LoginPage;
import base.ExcelFunctions;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest extends BaseTest {
    //Testing for https://www.fax.plus/ as base App

    @DataProvider(name = "Test1")
    public Object[][] getDataFromExcel() throws Exception {
        int rowsToSelect[] = {1};
        return ExcelFunctions.getSpecificRows("Login.xlsx", "Sheet1", rowsToSelect);
    }

    @Test(dataProvider = "Test1", priority = 0)
    public void testLoginSuccess(String emailId, String password) {
        HomePage homePage = new HomePage(driver);
        homePage.goTo("");
        homePage.clickLogin();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail(emailId);
        loginPage.clickLogin();
        loginPage.waitforPasswordVisible();
        loginPage.enterPassword(password);

        loginPage.clickLogin();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
        loginPage.waitVisible(By.id("user-menu"));
        String newUrl = driver.getCurrentUrl();
        System.out.println("Navigated to: " + newUrl);
        Assert.assertTrue(newUrl.contains("https://app.fax.plus/faxes/inbox"), newUrl);
    }

    @DataProvider(name = "testLoginWithInvalidPassword")
    public Object[][] getDataForTest2() throws Exception {
        int rowsToSelect[] = {2};
        return ExcelFunctions.getSpecificRows("Login.xlsx", "Sheet1", rowsToSelect);
    }

    @Test(dataProvider = "testLoginWithInvalidPassword", priority = 1)
    public void testLoginWithInvalidPassword(String email, String password) {
        HomePage homePage = new HomePage(driver);
        homePage.goTo("");
        homePage.clickLogin();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        LoginPage loginpage = new LoginPage(driver);
        loginpage.waitforEmailVisible();
        loginpage.enterEmail(email);
        loginpage.clickLogin();
        loginpage.waitforPasswordVisible();
        loginpage.enterPassword(password);
        loginpage.clickLogin();

        //TODO move to login page
        loginpage.waitVisible(By.xpath("//div[@class='css-cs5tpk-base-error']/span"));
        String message = driver.findElement(By.xpath("//div[@class='css-cs5tpk-base-error']/span")).getText();
        Assert.assertEquals(message, "Invalid email or password. Please try again.");
    }

    @Test(dataProvider = "Test1", priority = 2)
    public void testRememberMe(String email, String password) {
        HomePage homepage = new HomePage(driver);
        homepage.goTo("");
        homepage.clickLogin();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        LoginPage loginPage = new LoginPage(driver);
        loginPage.waitforEmailVisible();
        loginPage.enterEmail(email);
        loginPage.checkRememberMe();
        loginPage.clickLogin();
        loginPage.waitforPasswordVisible();
        loginPage.enterPassword(password);
        loginPage.clickLogin();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));

        //TODO move to login page
        loginPage.waitVisible(By.id("user-menu"));
        System.out.println("First time login");
        homepage.goTo("");
        homepage.clickLogin();
        System.out.println("Second time login");
        //TODO move to login page
        loginPage.waitVisible(By.id("user-menu"));
    }

    @Test(dataProvider = "Test1", priority = 3)
    public void testSsoLogin(String email, String password) {
        HomePage homePage = new HomePage(driver);
        homePage.goTo("");
        homePage.clickLogin();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        LoginPage loginPage = new LoginPage(driver);
        loginPage.waitforEmailVisible();
        loginPage.enterEmail(email);
        loginPage.clickLogin();
        loginPage.waitforPasswordVisible();
        loginPage.enterPassword(password);
        loginPage.clickLogin();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
        loginPage.waitVisible(By.id("user-menu"));

        //Login to another app
        homePage.goTo("https://www.sign.plus/");
        homePage.clickLogin();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        loginPage.waitVisible(By.id("user-menu"));
    }

    @Test(dataProvider = "Test1", priority = 4)
    public void logout(String emailId, String password) {
        HomePage homepage = new HomePage(driver);
        homepage.goTo("");
        homepage.clickLogin();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        LoginPage loginpage = new LoginPage(driver);
        loginpage.enterEmail(emailId);
        loginpage.clickLogin();
        loginpage.waitforPasswordVisible();
        loginpage.enterPassword(password);
        loginpage.clickLogin();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
        loginpage.waitVisible(By.id("user-menu"));
        driver.findElement(By.id("user-menu")).click();
        loginpage.waitVisible(By.xpath("//li[@data-cy='logout-btn']"));
        driver.findElement(By.xpath("//li[@data-cy='logout-btn']")).click();
    }

    //Out of scope
    //SQL injection
    //Reset Password
    //Cloudflare restriction-In production environment sometimes we face cloudflare restriction due to this tests fail. It's better to use QA environment to run automation tests.
}
