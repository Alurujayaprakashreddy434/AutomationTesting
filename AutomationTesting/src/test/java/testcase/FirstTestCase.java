package testcase;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FirstTestCase {

	public static void main(String[] args) {
		
		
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
