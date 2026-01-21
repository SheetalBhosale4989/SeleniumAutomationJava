package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

public class Driverfactory {
    private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    public static WebDriver getDriver() {
        if (tlDriver.get() == null) {
            String browser = ConfigReader.get("browser");
            if (browser.equalsIgnoreCase("chrome")) {
                WebDriverManager.chromedriver().setup();
                tlDriver.set(new ChromeDriver());
            }
            else  if (browser.equalsIgnoreCase("firefox")) {
                WebDriverManager.firefoxdriver().setup();
                tlDriver.set(new FirefoxDriver());
            }
            // support other browsers similarly

            WebDriver driver = tlDriver.get();
            driver.manage().window().maximize();
            long waitSecs = Long.parseLong(ConfigReader.get("implicitWait"));
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(waitSecs));
        }
        return tlDriver.get();
    }

    public static void quitDriver() {
        if (tlDriver.get() != null) {
            tlDriver.get().quit();
            tlDriver.remove();
        }
    }

    //Out of scope
    //Currently tested for chrome browser. This project can be configured to test different browsers.
}
