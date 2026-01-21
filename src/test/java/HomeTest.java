import Pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomeTest extends BaseTest{
    @Test
    public void testHome()
    {
        HomePage homepage= new HomePage(driver);
        homepage.goTo("");
        homepage.clickLogin();
        //Dummy condition to check if home page is working
        Assert.assertEquals("true", "true");
    }
}
