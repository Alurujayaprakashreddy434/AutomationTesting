package testcase;

import java.time.Duration;
import java.time.LocalDate;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import base.BaseTest;

public class FirstTestFW extends BaseTest {
	@Test
	public static void LoginTest() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.findElement(By.linkText(loc.getProperty("Signin_button"))).click();
		driver.findElement(By.id(loc.getProperty("username"))).sendKeys("alurujayaprakashreddy@gmail.com");
		driver.findElement(By.id(loc.getProperty("password"))).sendKeys("Prakash@123");
		driver.findElement(By.xpath(loc.getProperty("signin_button1"))).click();
		String pageTitle=driver.getTitle();
		System.out.println("Page Title = "+pageTitle);
		
	}
}
