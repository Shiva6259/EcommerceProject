package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponents.AbstractComponent;

public class CheckoutPage extends AbstractComponent{
	WebDriver driver;
	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	//driver.findElement(By.cssSelector("input[placeholder='Select Country']")).sendKeys("India");
	@FindBy(css="input[placeholder='Select Country']")
	WebElement inputele;
	By results=By.cssSelector(".ta-results");
	//driver.findElement(By.cssSelector(".ta-results button:last-of-type")).click();
	@FindBy(css=".ta-results button:last-of-type")
	WebElement selectCountry;
	@FindBy(css="a[class*='ng-star-inserted']")
	WebElement placeorderbtn;
	public void selectcountry(String countryName) {
		Actions a=new Actions(driver);
		a.sendKeys(inputele,countryName).build().perform();
		waitForElementToAppear(results);
		selectCountry.click();
	}
	public ConfirmationPage clickOnBtn() {
//		WebElement placeorderbtn=driver.findElement(By.cssSelector("a[class*='ng-star-inserted']"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();",placeorderbtn);
		ConfirmationPage confirmationpage=new ConfirmationPage(driver);
		return confirmationpage;
	}
}
