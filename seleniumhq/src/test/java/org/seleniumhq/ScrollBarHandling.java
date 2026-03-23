package org.seleniumhq;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ScrollBarHandling {
  @Test
  public void f() throws InterruptedException {
	  
	  WebDriver d= new ChromeDriver();
	  d.get("https://practice.expandtesting.com/scrollbars");
	  d.navigate().refresh();
	  JavascriptExecutor j=(JavascriptExecutor) d;
	  Thread.sleep(4000);
	  j.executeScript("window.scrollBy(0,300)");// down
	  Thread.sleep(4000);
	  j.executeScript("window.scrollBy(0,-300)");//up
	  WebElement link=d.findElement(By.xpath("//a[@class='my-link']"));
	  j.executeScript("arguments[0].scrollIntoView();",link);
	  link.click();
	  
	  
  }
}
