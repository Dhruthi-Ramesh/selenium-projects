package Selenium;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;

public class  navigation {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.manage().window().setSize(new Dimension(200,600));
		Thread.sleep(2000);
		driver.manage().window().setPosition(new Point(300,500));
		Thread.sleep(2000);
		driver.navigate().to("https://www.myntra.com");
		driver.navigate().back();
		driver.navigate().refresh();
		driver.navigate().forward();
		
	}

}

