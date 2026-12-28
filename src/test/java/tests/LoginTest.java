package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver =new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
		WebElement t=driver.findElement(By.id("user-name"));
		t.sendKeys("standard_user");
		WebElement tt=driver.findElement(By.id("password"));
		tt.sendKeys("secret_sauce");
		WebElement p=driver.findElement(By.id("login-button"));
		p.click();
		Thread.sleep(10);
		
		
	}

}
