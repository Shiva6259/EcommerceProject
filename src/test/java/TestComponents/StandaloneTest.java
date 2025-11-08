package TestComponents;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StandaloneTest {

	public static void main(String[] args) {
		String productName="ZARA COAT 3";
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	driver.findElement(By.cssSelector("input[type='email']")).sendKeys("wack@gmail.com");
	driver.findElement(By.cssSelector("input[type='password']")).sendKeys("1234");
	driver.findElement(By.xpath("//input[@name=\"login\"]")).click();
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
	List<WebElement> products=driver.findElements(By.cssSelector("div[class*='mb-3']"));
	WebElement result=products.stream().filter(product->product.findElement(By.xpath("(//div[@class='card-body'])/h5")).getText().equalsIgnoreCase(productName)).findFirst().orElse(null);
	result.findElement(By.xpath("(//div[@class=\"card-body\"]/button)[2]")).click();
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".toast-container")));
	wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
	driver.findElement(By.xpath("//button[@routerlink=\"/dashboard/cart\"]")).click();
	List<WebElement> cartProducts=driver.findElements(By.cssSelector(".cartSection h3"));
	boolean match=cartProducts.stream().anyMatch(cartproduct->cartproduct.getText().equalsIgnoreCase(productName));
	Assert.assertTrue(match);
	driver.findElement(By.cssSelector(".totalRow button")).click();
	driver.findElement(By.cssSelector("input[placeholder=\"Select Country\"]")).sendKeys("India");
	wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".ta-results")));
	driver.findElement(By.cssSelector(".ta-results button:last-of-type")).click();
	WebElement placeorderbtn=driver.findElement(By.cssSelector("a[class*='ng-star-inserted']"));
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("arguments[0].click();",placeorderbtn);
	String resultText=driver.findElement(By.cssSelector(".hero-primary")).getText();
	Assert.assertEquals(resultText,"THANKYOU FOR THE ORDER.");
	driver.quit();
	}

}
