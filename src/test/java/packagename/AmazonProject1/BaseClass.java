package packagename.AmazonProject1;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class BaseClass {
	
	WebDriver driver;
	
	@BeforeTest
	public void Launchingthebrowser() {
		
		driver = new ChromeDriver();
		driver.get("https://www.hopscotch.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
		//driver.navigate().refresh();
	}
 @AfterTest
 public void teardown() {
	 driver.quit();
 }
	
}
