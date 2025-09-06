package packagename.AmazonProject1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {

	
	
	WebDriver driver;
	
	public CheckoutPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="mobile")
	WebElement mobile;
	
	@FindBy(xpath="//button[text()=\"Continue\"]")
	WebElement continuebtn;
	
	public void continueprocess() {
		mobile.sendKeys("8009900785");
		continuebtn.click();
	}
	
}
