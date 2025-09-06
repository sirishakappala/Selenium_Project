package packagename.AmazonProject1;

import org.testng.annotations.Test;

public class EndToEndTextCase extends BaseClass{

	@Test
	public void searchProducts() throws InterruptedException {
	HomePage homepage= new HomePage(driver);
	homepage.searchProduct();
	ProductsListingPage product= new ProductsListingPage(driver);
	product.addProductToCart(driver);
	CartPage cartpage = new CartPage(driver);
	cartpage.checkout();
	CheckoutPage checkoutPage = new CheckoutPage(driver);
	checkoutPage.continueprocess();
	}
	
}
