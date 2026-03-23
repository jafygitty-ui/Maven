package test1;

import org.testng.annotations.Test;
import Base1.NewTest;
import pages.Login;

public class NewTest1 extends NewTest {
    @Test
    public void run() throws InterruptedException {
        Login lp = new Login(dr);
        
        // Using the combined method for cleaner code
        lp.registerUser("Tom", "Cruise", "tom@gmail.com", "123123");
        
        Thread.sleep(3000); // Only for demo; use Explicit Waits in real projects
    }
}
