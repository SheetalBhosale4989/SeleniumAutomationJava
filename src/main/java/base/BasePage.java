package base;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        long explicitWait = Long.parseLong(ConfigReader.get("explicitWait"));
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
    }

    public void goTo(String path) {
        String baseUrl = ConfigReader.get("baseUrl");
        if (path.startsWith("http")) {
            driver.get(path);
        } else {
            driver.get(baseUrl + path);
        }
    }

    public void waitVisible(By loc) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(loc));
    }

    protected void click(By loc) {
        waitVisible(loc);
        driver.findElement(loc).click();
    }

    protected void pressTab(By loc)
    {
        driver.findElement(loc).sendKeys(Keys.TAB);
    }

    protected void pressTab(By loc,String text)
    {
        driver.findElement(loc).sendKeys(text,Keys.TAB);
    }

    protected void type(By loc, String text) {
        waitVisible(loc);
        driver.findElement(loc).clear();
        driver.findElement(loc).sendKeys(text);
    }
}
