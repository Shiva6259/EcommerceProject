package TestComponents;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import BaseTestComponents.BaseTest;
import PageObjects.CartPage;
import PageObjects.CheckoutPage;
import PageObjects.ConfirmationPage;
import PageObjects.OrdersPage;
import PageObjects.ProductsPage;
public class StandaloneTestForPageObjects extends BaseTest{
	String productName="ZARA COAT 3";
	//String productName="";
	@Test(dataProvider="getData",groups= {"DataSetsTests"})
	public void submitorder(HashMap<String,String> map) throws IOException
	{
	
	ProductsPage productspage=landingpage.loginApplication(map.get("email"),map.get("password"));
	List<WebElement> products=productspage.getProductsList();
	productspage.addProductToCart(map.get("productName"));
	CartPage cartpage=productspage.gotToCartPage();
	Boolean match=cartpage.verifyProductDisplay(map.get("productName"));
	Assert.assertTrue(match);
	CheckoutPage checkoutpage=cartpage.goTocheckout();
	checkoutpage.selectcountry("India");
	ConfirmationPage confirmationpage=checkoutpage.clickOnBtn();
	String resultText=confirmationpage.confirmationMsg();
	Assert.assertEquals(resultText,"THANKYOU FOR THE ORDER.");
	}
	@Test(dependsOnMethods= {"submitorder"})
	public void OrdersHistoryTest() {
		ProductsPage productspage=landingpage.loginApplication("wack@gmail.com", "1234");
		OrdersPage orderspage=productspage.goToOrdersPage();
		Boolean match=orderspage.verifyOrdersDisplay(productName);
		Assert.assertTrue(match);
	}
	
	@DataProvider
	public Object[][] getData() throws IOException {
		List<HashMap<String,String>> data=getJsonDataToMap(System.getProperty("user.dir")+"//src//test//java//data//PurchaseOrder.json");
		return new Object[][] {{data.get(0)},{data.get(1)}};
	}
}
