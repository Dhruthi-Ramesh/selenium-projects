package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class tagName {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		String expectedUrl="https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
		String expectedTitle="dashboard";
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(2000);
		WebElement username=driver.findElement(By.name("username"));
		username.sendKeys("Admin");
		Thread.sleep(2000);
		WebElement password=driver.findElement(By.name("password"));
		password.sendKeys("admin123");
		Thread.sleep(2000);
		WebElement submit=driver.findElement(By.tagName("button"));
		submit.click();
		String actualUrl=driver.getCurrentUrl();
		String actualTitle=driver.getTitle();
		if(actualUrl.contains(expectedTitle))
			System.out.println("URL validation is successful");
		else
			System.out.println("url validation is failed");
		Thread.sleep(1000);

	}

}
//URL validation is successful
