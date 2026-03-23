package Base1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class NewTest {
    protected WebDriver dr; // Don't initialize here

    @BeforeMethod
    public void beforeMethod() {
        dr = new ChromeDriver(); // Initialize here
        dr.manage().window().maximize();
        dr.get("https://sauce-demo.myshopify.com/account/register");
    }

    @AfterMethod
    public void afterMethod() {
        if (dr != null) {
            dr.quit();
        }
    }
}
