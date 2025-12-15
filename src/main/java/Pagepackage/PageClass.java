package Pagepackage;

import java.awt.Window;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class PageClass {
	
WebDriver driver;

@FindBy(xpath="//*[@class='purplle-logo c-pointer']")
WebElement home;

@FindBy(xpath="//*[@class='page-container']")
List <WebElement> links;

@FindBy(xpath="//input[@placeholder='What are you looking for?']")
WebElement search;

@FindBy(xpath="//*[@class='input-field']/input")
WebElement inputs;

@FindBy(xpath="//*[@class='tx-blk1i']")
WebElement categories;

@FindBy(xpath="//*[contains(text(),'Hair Care Kit')]")
WebElement haircarekit;

@FindBy(xpath="//*[text()='Apply Filter']")
WebElement applyfilter;

@FindBy(xpath="//*[@id='408204']")
WebElement firstproduct;

@FindBy(xpath="//*[@class='inner-box inner-box__second d-flex']")
List <WebElement> menus;

@FindBy(xpath="(//*[@class='item'])[1]")
WebElement Shopitems;

@FindBy(xpath="//*[@class='mb-1 cursor-pointer ng-star-inserted']/a")
WebElement lipoption;

@FindBy(xpath="//*[@placeholder=' Search Categories']")
WebElement searchcategories;

@FindBy(xpath="//*[contains(text(),'Added to Cart')]")
WebElement added_to_cart;

@FindBy(xpath="(//*[@class='placeholder-24 d-inline-block'])[2]")
WebElement cartoption;

@FindBy(xpath="//*[@class='pd16 bg-w']")
WebElement pricepng;

	public PageClass(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void verify_title() {
		String acttitle=driver.getTitle();
		String exptitle="Buy Beauty & Cosmetic Products Online In India at Best Price | Purplle.com";
		Assert.assertEquals(acttitle, exptitle);
	}
	
	public void print_number_links() {
		List<WebElement> Links = driver.findElements(By.tagName("a"));
		System.out.println("Total number of links: " + Links.size());
	}
	
	public void Search_option(String input) throws Exception {
		search.click();
		inputs.sendKeys(input);
		Actions act = new Actions(driver);
		act.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
		Thread.sleep(1000);
	}
	
	public void click_categories() throws Exception {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		categories.click();
		Thread.sleep(1000);
		searchcategories.sendKeys("Hair Care Kit");
		Thread.sleep(1000);
		haircarekit.click();
		js.executeScript("arguments[0].click()", applyfilter);
	}
	
	public void product_checkout() throws Exception {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView", firstproduct);
		js.executeScript("arguments[0].click()", firstproduct);
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(1000));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Added to Cart')]")));
		File m = added_to_cart.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(m, new File("./Screenshot/popup.png"));
	}
	
	public void display_menus()
	{
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.purplle.com/");
		for(WebElement menu:menus) {
			String men = menu.getText();
			System.out.println("Menus: "+men);
		}
	}
	
	public void shopcategories() {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView", Shopitems);
		Actions act = new Actions(driver);
		act.moveToElement(Shopitems).perform();
	}
	
	public void lipcare_option() {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView", lipoption);
		js.executeScript("arguments[0].click()", lipoption);
		ArrayList <String> ele = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(ele.get(0));
		}
	
	public void display_cart() {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView", cartoption);
		js.executeScript("arguments[0].click()", cartoption);
	}
	
	public void order_price_details() throws Exception {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView", pricepng);
		Thread.sleep(1000);
		File m = pricepng.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(m, new File("./Screenshot/pricedetails.png"));
		js.executeScript("arguments[0].scrollIntoView", home);
		home.click();
		//Thread.sleep(1000);
	
	}
}
