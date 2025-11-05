package testcase;

import java.time.Duration;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import base.BaseTest;

public class FirstTestFW extends BaseTest {
	@Test
	public static void LoginTest() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.findElement(By.linkText("Sign In")).click();
		driver.findElement(By.id("luser")).sendKeys("alurujayaprakashreddy@gmail.com");
		driver.findElement(By.id("password")).sendKeys("Prakash@123");
		driver.findElement(By.xpath("//button[@class='btn btn-green signin-button']")).click();
		String pageTitle=driver.getTitle();
		System.out.println("Page Title = "+pageTitle);
		
	}
}
