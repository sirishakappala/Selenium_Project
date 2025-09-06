package packagename.AmazonProject1;

import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	WebDriver driver;
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="//a[@class=\"search search-icon\"]")
	WebElement searchicon;
	
	@FindBy(xpath="(//form/input[@type=\"search\"])[3]")
	WebElement searchinput;
	
	@FindBy(xpath="//a[@class=\"hs-suggest margin-0px-p-tag ng-binding\"]")
	List<WebElement> product;
	
	public void searchProduct() {
		searchicon.click();
		searchinput.sendKeys("shoe");
		product.get(0).click();
	}
	
	
}



/*@FindBy(xpath="//button[.=\"Continue shopping\"]")
WebElement continueShopping;
@FindBy(xpath="//span[text()=\"Hello, sign in\"]")
WebElement mousehover;
@FindBy(xpath="//a[.=\"Start here.\"]")
WebElement NewCustomer;
@FindBy(xpath="//span[text()=\"Sign in\"]")
WebElement login;
@FindBy(xpath="//input[@placeholder=\"Search Amazon.in\"]")
WebElement search;

public void newCustomerCreation(WebDriver driver) {
	//continueShopping.click();
	Actions a = new Actions(driver);
	a.moveToElement(mousehover).build().perform();
	NewCustomer.click();
}
public void existingCustomer(WebDriver driver) {
	//continueShopping.click();
	Actions a = new Actions(driver);
	a.moveToElement(mousehover).build().perform();
	login.click();
}
public void SearchProduct() {
	search.sendKeys("shoe" +Keys.ENTER);
}*/