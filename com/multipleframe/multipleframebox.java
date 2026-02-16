package com.multipleframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import library.Reusability;
import utility.HelperClass;

public class multipleframebox {

	public WebDriver driver;
	
	@Test
	public void multipleFrames() {
		driver = HelperClass.startBrowser("chrome");
		driver.navigate().to("file:///D:/Multipleframe/IFrames.html");
		Reusability.capturedScreenshots(driver, "Launch Screenshot");
		int totalNumberOfFrames = driver.findElements(By.tagName("iframe")).size();
		System.out.println("Total Numebr of Frames: " + totalNumberOfFrames);
		
		driver.switchTo().frame("EasyCalculation");
		driver.get("https://www.login.hiox.com/login?referrer=easycalculation.com");
		driver.manage().window().maximize();
		driver.findElement(By.id("log_email")).sendKeys("9740673180");
		driver.findElement(By.id("log_password")).sendKeys("raghuBN@123");
		driver.findElement(By.xpath("//input[@name='log_submit']")).click();
		
		
		driver.navigate().to("file:///D:/Multipleframe/IFrames.html");
		driver.findElement(By.xpath("/html/body/a")).click();
		
		driver.navigate().to("https://www.selenium.dev/");
		driver.findElement(By.xpath("//span[normalize-space()='Downloads']")).click();
		Reusability.capturedScreenshots(driver, "Take 2nd Screenshot");
		
		driver.navigate().to("file:///D:/Multipleframe/IFrames.html");
		
		driver.switchTo().frame("Swag Labs");
		driver.navigate().to("https://www.saucedemo.com/");
		driver.findElement(By.xpath("/html/body")).click();
		
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		Reusability.capturedScreenshots(driver, "Close Screenshot");
		
		
	}
	
}
