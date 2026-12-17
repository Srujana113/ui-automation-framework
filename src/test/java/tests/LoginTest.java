package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest {
	 WebDriver driver;

	    @BeforeMethod
	    public void setUp() {
	        driver = new ChromeDriver();          // Selenium Manager downloads the driver automatically
	        driver.manage().window().maximize();
	        driver.get("https://www.saucedemo.com");
	    }
	    @Test
	    public void validLogin() {
	    	driver.findElement(By.id("user-name")).sendKeys("standard_user");
	    	driver.findElement(By.id("password")).sendKeys("secret_sauce");
	    	driver.findElement(By.id("login-button")).click();
	    	String url=driver.getCurrentUrl();
	    	Assert.assertTrue(url.contains("inventory.html"));
	    }
	    
	    @Test
	    public void invalidLogin() {
	    		driver.findElement(By.cssSelector("#user-name")).sendKeys("standard_user");	
	    		driver.findElement(By.cssSelector("#password")).sendKeys("wrong123");
	    		driver.findElement(By.cssSelector("#login-button")).click();
	    		WebElement err=driver.findElement(By.cssSelector("[data-test='error']"));
	    		String err_msg=err.getText();
	    		Assert.assertTrue(err_msg.contains("Username and password do not match"));
	    }
	    @Test
	    public void lockedOutUser() {
    		driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("locked_out_user");	
    		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("secret_sauce");
    		driver.findElement(By.xpath("//input[@id='login-button']")).click();
    		WebElement err=driver.findElement(By.xpath("//*[@data-test='error']"));
    		String err_msg=err.getText();
    		Assert.assertTrue(err_msg.contains("Sorry, this user has been locked out"));
    }
	    
	    @AfterMethod
	    public void tearDown() {
	        driver.quit();
	    }

}
