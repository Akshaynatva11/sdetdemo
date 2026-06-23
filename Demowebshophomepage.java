package Demowebshop;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Demowebshophomepage {
	WebDriver driver;
	WebDriverWait wait;
	
	public Demowebshophomepage(WebDriver driver) {
		this.driver=driver;
		wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	}
	
	//By book=By.cssSelector("a[href='/books']");
	By book=By.partialLinkText("Books");
    public static By bookitem=By.xpath("//*[@id=\"add-to-cart-button-13\"]");
    By searchbar=By.id("small-searchterms");
    By searchbtn=By.xpath("//input[@class='button-1 search-box-button']");
	By computers=By.cssSelector("a[href='/computers']");
	By electronics=By.cssSelector("a[href='/electronics']");
	
	public WebElement book() {
		return driver.findElement(book);

	}
	public void  bookitem() throws InterruptedException {
		
		driver.findElement(searchbar).sendKeys("Computing and Internet");
		Thread.sleep(5000);
		driver.findElement(searchbar).sendKeys(Keys.DOWN);
		driver.findElement(searchbar).sendKeys(Keys.ENTER);
		Thread.sleep(5000);
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(bookitem)));
		driver.findElement(bookitem).click();
		
	}
	public WebElement computers() {
		return driver.findElement(computers);
		
	}
    public WebElement electronics() {
    	return driver.findElement(electronics);
    }
	
}
