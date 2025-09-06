package packagename.AmazonProject1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class CreateAccountPage {
	
	WebDriver driver;
	
	public CreateAccountPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="ap_phone_number")
	WebElement mobileNo;
	
	@FindBy(name="customerName")
	WebElement customerName;
	
	@FindBy(name="password")
	WebElement newpassword;
	
	@FindBy(xpath="//input[@id=\"continue\"]")
	WebElement mobileverification;
	
	@FindBy(xpath="//input[@type=\"submit\"]")
	WebElement CreateAmazonAccount;
	
	//@FindBy(xpath="")
	
	@FindBy(xpath="//span[@id=\"auth-reclaim-phone-number-text\"]")
	WebElement textMessage;
	
	
	public void CreateNewAccount() throws InterruptedException {
		mobileNo.sendKeys("8885799098");
		customerName.sendKeys("Cri");
		newpassword.sendKeys("Cri3629@");
		mobileverification.click();
		CreateAmazonAccount.click();
		//Assert.assertEquals(textMessage,"+91 9908787302 Change");
	}
	
}
