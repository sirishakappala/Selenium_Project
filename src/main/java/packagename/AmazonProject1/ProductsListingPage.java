package packagename.AmazonProject1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class ProductsListingPage {
	WebDriver driver;
	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	public ProductsListingPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//img[@alt=\"Text Applique Athletic Shoes \"]")
	WebElement image;
	
	@FindBy(xpath="(//span[@class=\"size ng-binding\"])[1]")
	WebElement size;
	
	@FindBy(xpath="(//button[@class=\"button sticky-button\"])[1]")
	WebElement addtocart;
	
	@FindBy(xpath="(//div[@class=\"cart-link\"])[2]")
	WebElement viewCart;
	@FindBy(xpath="//a[@class=\"product-card-anchor\"]")
	List<WebElement> assshoe;
	
	public void addProductToCart(WebDriver driver) throws InterruptedException {
		int count=assshoe.size();
		System.out.println(count);
		Assert.assertEquals(assshoe.size(),count );
		Actions a = new Actions(driver);
		a.moveToElement(image).perform();
		size.click();
		addtocart.click();
		Thread.sleep(1000);
		wait.until(ExpectedConditions.visibilityOf(viewCart));
		viewCart.click();
	}
}
