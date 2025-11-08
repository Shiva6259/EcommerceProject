package TestComponents;
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseTestComponents.BaseTest;
import EcommerceFramework.BaseTestComponents.RetryAnalyzer;
import PageObjects.CartPage;
import PageObjects.ProductsPage;
public class ErrorValidations extends BaseTest{
	@Test(groups= {"ErrorHandling"},retryAnalyzer=RetryAnalyzer.class)
	public void ErrorCredentials() throws IOException
	{
	String productName="ZARA COAT 3";
	ProductsPage productspage=landingpage.loginApplication("shiva@gmail.com", "1234");
	String msg=landingpage.errorMessage();
	Assert.assertEquals("Incorrect email or password.",landingpage.errorMessage());
	}
	@Test
	public void ErrorProduct() {
		String productName="ZARA COAT 3";
		ProductsPage productspage=landingpage.loginApplication("qe@gmail.com", "Password@1");
		List<WebElement> products=productspage.getProductsList();
		productspage.addProductToCart(productName);
		CartPage cartpage=productspage.gotToCartPage();
		Boolean match=cartpage.verifyProductDisplay("ZARA COAT 33");
		Assert.assertFalse(match);
	}
}
