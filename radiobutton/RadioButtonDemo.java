package radiobutton;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import utility.HelperClass;

public class RadioButtonDemo {
	
	public WebDriver driver;
	@Test
	public void radioButtonTest() throws Exception {
		driver = HelperClass.startBrowser("chrome");
		driver.navigate().to("https://testautomationpractice.blogspot.com/");
		driver.findElement(By.xpath("//label[@for='male']")).click();
		driver.findElement(By.xpath("//label[@for='female']")).click();
		driver.quit();
	}
	
}
