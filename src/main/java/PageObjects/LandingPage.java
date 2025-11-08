package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent {
	WebDriver driver;
	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(css="input[type='email'")
	WebElement Email;
	@FindBy(css="input[type='password'")
	WebElement Password;
	@FindBy(xpath="//input[@name='login']")
	WebElement loginBtn;
	@FindBy(css="[class*='toast-error']")
	WebElement errorMsg;
	public void gotTo() {
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}
	public ProductsPage loginApplication(String email,String password) {
		Email.sendKeys(email);
		Password.sendKeys(password);
		loginBtn.click();
		ProductsPage productspage=new ProductsPage(driver);
		return productspage;
	}	
	public String errorMessage() {
		waitForWebElementToAppear(errorMsg);
		return errorMsg.getText();
	}
}
