package homepage;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import utilities.Utility;

public class TopMenuTest extends Utility {
    String baseUrl = "https://demowebshop.tricentis.com/";

    @Before
    public void setUp(){
        openBrowser(baseUrl);
    }


    public void selectMenu (String menu) {
        clickOnElement(By.linkText(menu));

    }
    @Test
    public void verifyPageNavigation() {
        selectMenu("Computers");
        String expected = "Computers";
        String actual = getTextFromElement(By.xpath("//h1"));
        Assert.assertEquals(actual, expected,"Navigation failed");

    }
    @After
    public void tearDown(){
        closeBrowser();
    }

}
