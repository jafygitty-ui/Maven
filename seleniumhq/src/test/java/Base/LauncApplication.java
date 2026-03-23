package Base;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;

public class LauncApplication {
    
	WebDriver dr= new ChromeDriver();
	@Test
  public void f() {
  }
  @BeforeMethod
  public void beforeMethod() {
		  dr.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		  dr.manage().window().maximize();
  }

  @AfterMethod
  public void afterMethod() {
	  dr.quit();
  }

}
