package packagename.AmazonProject1;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class LoginPage {
  
	WebDriver driver;

	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id="ap_email_login")
	WebElement emailID;
	@FindBy(xpath="//input[@type=\"submit\"]")
	WebElement submit;
	@FindBy(xpath="//input[@type=\"submit\"]")
	WebElement createAccountbtn;
	@FindBy(name="password")
	WebElement password;
	@FindBy(xpath="(//div[@class=\"a-alert-content\"])[1]")
	WebElement text;
	
	public void CreateAccount() {
		emailID.sendKeys("ippilivenkatesh98@gmail.com");
		submit.click();
		createAccountbtn.click();
	}
	
	public void Logindetails() {
		emailID.sendKeys("naveenrokk99@gmail.com");
		submit.click();
		password.sendKeys("Naveen@123");
		submit.click();
	}
	public void Invaliddetails() {
		emailID.sendKeys("test@gmail.com");
		submit.click();
		password.sendKeys("Naveen@123");
		submit.click();
		wait.until(ExpectedConditions.visibilityOf(text));
		Assert.assertEquals(text,"Your password is incorrect");
	}
}
