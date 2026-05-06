package Selenium;

import org.openqa.selenium.chrome.ChromeDriver;

public class validationMethods {

	public static void main(String[] args) throws InterruptedException {
		String expectedUrl="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
		String expectedTitle="OrangeHRM";
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(1000);
		driver.manage().window().maximize();
		Thread.sleep(1000);
		String actualTitle=driver.getTitle();
		Thread.sleep(1000);
		String actualUrl=driver.getCurrentUrl();
		String sourcecode=driver.getPageSource();
		
		System.out.println(actualTitle);
		System.out.println(actualUrl);
		System.out.println(sourcecode);
//		if(actualUrl.equals(expectedUrl))
		if(actualUrl.contains(expectedTitle))
			System.out.println("URL validation is successful");
		else
			System.out.println("url validation is failed");
		Thread.sleep(1000);
		driver.quit();
		
	}

}
