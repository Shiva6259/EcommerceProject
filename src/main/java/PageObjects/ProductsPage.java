package PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import AbstractComponents.AbstractComponent;

public class ProductsPage extends AbstractComponent {
	WebDriver driver;
	public ProductsPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	By toastMsg=By.cssSelector(".toast-container");
//	By spinner=By.cssSelector(".ng-animating");
	@FindBy(css=".ng-animating")
	WebElement spinner;
	By productsBy=By.cssSelector("div[class*='mb-3']");
	@FindBy(css="div[class*='mb-3']")
	List<WebElement> products;
	////div[@class='card-body'])/h5
	//By.xpath("(//div[@class=\"card-body\"]/button)[2]")
//	By addToCartBtn=By.xpath("(//div[@class='card-body']/button)[2])");
	By addToCart=By.cssSelector(".card-body button:last-of-type");
	public List<WebElement> getProductsList() {
		waitForElementToAppear(productsBy);
		return products;
	}
	public WebElement getProductByName(String productName) {
		WebElement result=products.stream().filter(product->product.findElement(By.cssSelector("h5 b"))
				.getText().equalsIgnoreCase(productName)).findFirst().orElse(null);
		return result;
	}
	public void addProductToCart(String productName) {
		WebElement  prod=getProductByName(productName);
		prod.findElement(addToCart).click();
		waitForElementToAppear(toastMsg);
		waitForElementToDisAppear(spinner);
	}
}
