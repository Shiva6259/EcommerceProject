package BaseTestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import PageObjects.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;
public class BaseTest {
	public WebDriver driver;
	public LandingPage landingpage;
public WebDriver initializedriver() throws IOException {
	Properties prop=new Properties();
	FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"//src//main//java//resources//GlobalProperties.properties");
	prop.load(fis);
	if(prop.getProperty("browser").equalsIgnoreCase("chrome")) {
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();	
	}else if(prop.getProperty("browser").equalsIgnoreCase("edge")) {
		WebDriverManager.edgedriver().setup();
		driver=new EdgeDriver();
	}
	else if(prop.getProperty("browser").equalsIgnoreCase("firefox")) {
		WebDriverManager.firefoxdriver().setup();
		driver=new FirefoxDriver();
	}
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	return driver;
}
@BeforeMethod(alwaysRun=true)
public LandingPage launchApplication() throws IOException {
	driver=initializedriver();
	landingpage=new LandingPage(driver);
	landingpage.gotTo();
	return landingpage;
}
@AfterMethod(alwaysRun=true)
public void flash() {
	driver.quit();
}
public List<HashMap<String, String>> getJsonDataToMap(String Filepath) throws IOException {
	//read json to string
	File fis=new File(Filepath);
	//String jsonContent=FileUtils.readFileToString(new File(System.getProperty("user.dir")+"//src//test//java//data//DataReader.java"));
	String jsonContent=FileUtils.readFileToString(fis);
	//string to hashmap
	ObjectMapper mapper=new ObjectMapper();
	List<HashMap<String,String>>data=mapper.readValue(jsonContent,new TypeReference<List<HashMap<String,String>>>(){});
	return data;
	
 }
public String getScreenShot(String testcaseName,WebDriver driver) throws IOException {
	TakesScreenshot ts=(TakesScreenshot)driver;
	File source=ts.getScreenshotAs(OutputType.FILE);
	File des=new File(System.getProperty("user.dir")+"//reports//"+testcaseName+".png");
	FileUtils.copyFile(source,des);
	return System.getProperty("user.dir")+"//reports//"+testcaseName+".png";
}
}
