package AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import PageObjects.CartPage;
import PageObjects.OrdersPage;

public class AbstractComponent {
	WebDriver driver;
public AbstractComponent(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver,this);
}
//driver.findElement(By.xpath("//button[@routerlink=\"/dashboard/cart\"]")).click();
@FindBy(xpath="//button[@routerlink='/dashboard/cart']")
WebElement cartButton;
@FindBy(xpath="//button[@routerlink=\"/dashboard/myorders\"]")
WebElement ordersButton;
public void waitForElementToAppear(By FindBy) {
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
	wait.until(ExpectedConditions.visibilityOfElementLocated(FindBy));
}
public void waitForElementToDisAppear(WebElement ele) {
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
	wait.until(ExpectedConditions.invisibilityOf(ele));
}
public void waitForWebElementToAppear(WebElement FindBy) {
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
	wait.until(ExpectedConditions.visibilityOf(FindBy));
}
public CartPage gotToCartPage() {
	cartButton.click();
	CartPage cartpage=new CartPage(driver);
	return cartpage;
}
public OrdersPage goToOrdersPage() {
	ordersButton.click();
	OrdersPage orderspage=new OrdersPage(driver);
	return orderspage;
}
}
