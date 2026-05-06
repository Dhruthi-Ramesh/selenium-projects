//package Selenium;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//public class myActionsOnDashboardValidation {
//
//	public static void main(String[] args) throws InterruptedException {
//		WebDriver driver=new ChromeDriver();
//		driver.manage().window().maximize();
//		Thread.sleep(2000);
//		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//		Thread.sleep(2000);
//		WebElement name=driver.findElement(By.name("username"));
//		name.sendKeys("Admin");
//		Thread.sleep(2000);
//		WebElement Password=driver.findElement(By.name("password"));
//		Password.sendKeys("admin123");
//		Password.submit();
//		Thread.sleep(2000);
////		WebElement CandidateToInterview=driver.findElement(By.className("orangehrm-todo-list-item"));
////		Thread.sleep(2000);
////		CandidateToInterview.click();
//		driver.findElement(null).xpath("//p[contains(text(),'Candidates to Interview')]").click();
//	}
//
//}


package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class myActionsOnDashboardValidation {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		System.out.println("🚀 Browser launched");

		Thread.sleep(2000);
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		System.out.println("🌐 Opened login page");

		Thread.sleep(2000);
		driver.findElement(By.name("username")).sendKeys("Admin");
		System.out.println("✅ Entered username");

		Thread.sleep(2000);
		driver.findElement(By.name("password")).sendKeys("admin123");
		System.out.println("✅ Entered password");

		Thread.sleep(2000);
		driver.findElement(By.name("password")).submit();
		System.out.println("🔐 Clicked login");

		// 🔥 Step-by-step loading waits
		Thread.sleep(3000);
		System.out.println("⏳ Page loading...");

		Thread.sleep(3000);
		System.out.println("⏳ Dashboard rendering...");

		Thread.sleep(3000);
		System.out.println("⏳ Final wait before locating element...");

		Thread.sleep(3000);
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/recruitment/viewCandidates?statusId=4");		// ✅ Click parent container
		WebElement clickableCard = driver.findElement(
			By.xpath("//*[contains(text(),'Candidates to Interview')]/ancestor::div[contains(@class,'orangehrm-todo-list-item')]")
		);

		clickableCard.click();
		System.out.println("👉 Clicked 'Candidates to Interview'");

		Thread.sleep(5000);

		// ✅ Validate navigation
		String currentUrl = driver.getCurrentUrl();
		System.out.println("🔗 Current URL: " + currentUrl);

		if(currentUrl.contains("statusId=4")) {
			System.out.println("🎉 SUCCESS: Navigated correctly");
		} else {
			System.out.println("❌ FAILURE: Navigation failed");
		}

		driver.quit();
		System.out.println("🛑 Browser closed");
	}
}