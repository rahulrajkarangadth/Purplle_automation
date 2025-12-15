package Basepackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class BaseClass {
	
	public static WebDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new EdgeDriver();
		driver.get("https://www.purplle.com/");
		driver.manage().window().maximize();
	}
	@AfterTest
	public void close()
	{
		driver.quit();
	}
	

}
