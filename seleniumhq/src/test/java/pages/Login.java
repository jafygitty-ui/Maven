package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Login {
    protected WebDriver dr;

    public Login(WebDriver dr) {
        this.dr = dr;
    }

    private By fname = By.name("customer[first_name]");
    private By lname = By.name("customer[last_name]");
    private By email = By.name("customer[email]");
    // Fixed the likely typo in the name attribute below
    private By pwd = By.name("customer[password]"); 

    public void registerUser(String f, String l, String e, String p) {
        dr.findElement(fname).sendKeys(f);
        dr.findElement(lname).sendKeys(l);
        dr.findElement(email).sendKeys(e);
        dr.findElement(pwd).sendKeys(p);
    }
}
