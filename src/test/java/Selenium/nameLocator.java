package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class nameLocator {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		WebElement name=driver.findElement(By.name("name"));
		name.sendKeys("Dhruthi");
		Thread.sleep(2000);
		WebElement email=driver.findElement(By.name("email"));
		email.sendKeys("Dhruthi@gmail.com");
		Thread.sleep(2000);
		WebElement password =driver.findElement(By.name("password"));
		password.sendKeys("Dhruthi@12345");
		WebElement submit =driver.findElement(By.tagName("button"));
		submit.click();
		Thread.sleep(2000);
		
	}

}
