package packagename.AmazonProject1;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class CartPage {

	WebDriver driver;
	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	public CartPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[text()=\"Enter pincode for delivery\"]")
	WebElement pincode;
	
	@FindBy(name="pincode")
	WebElement value;
	
	@FindBy(xpath="//button[text()=\"CHECK\"]")
	WebElement check;
	
	@FindBy(xpath="//button[text()=\"PROCEED TO CHECKOUT\"]")
	WebElement checkout;
	
	public void checkout() {

		pincode.click();
		value.sendKeys("560010");
		check.click();
		wait.until(ExpectedConditions.visibilityOf(checkout));
		checkout.click();
	}
	
	
}
