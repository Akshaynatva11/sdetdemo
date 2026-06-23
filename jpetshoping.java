package Demowebshop;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class jpetshoping {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;


	public jpetshoping(WebDriver driver ){
		this.driver= driver;
		PageFactory.initElements(driver, this);
		 js = (JavascriptExecutor)driver;
	 wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	@FindBy(partialLinkText = "Reptiles") WebElement productCategory;
	@FindBy(partialLinkText = "RP-SN-01") WebElement productID;
	@FindBy(xpath= "//a[@href = \"/cart/addItemToCart?itemId=EST-12\"]") WebElement addToCart;
	@FindBy(linkText ="Proceed to Checkout") WebElement checkOut;
	@FindBy(xpath="//button[text()=\"Continue\"]") WebElement btn_continue;
	@FindBy(xpath = "//button[@type = \"submit\"]") WebElement submit_btn;
	public void selectcategory() throws InterruptedException {
		Thread.sleep(1000);
		wait.until(ExpectedConditions.elementToBeClickable(productCategory));
		productCategory.click();
	}
	public void selectProductID() throws InterruptedException {
		Thread.sleep(2000);
		wait.until(ExpectedConditions.elementToBeClickable(productID));
		productID.click();
	}

	public void addProductToCart() throws InterruptedException {
		Thread.sleep(1000);
		wait.until(ExpectedConditions.elementToBeClickable(addToCart));
		addToCart.click();
	}
	public void checkOut() throws InterruptedException {
		Thread.sleep(1000);
		wait.until(ExpectedConditions.elementToBeClickable(checkOut));
		checkOut.click();
		js.executeScript("window.scrollBy(0,2000)");
		Thread.sleep(1000);
		wait.until(ExpectedConditions.elementToBeClickable(btn_continue));
		btn_continue.click();	
	}
	public void confirmAndPlaceOrder() throws InterruptedException {
		js.executeScript("window.scrollBy(0,2000)");
		Thread.sleep(1000);
		wait.until(ExpectedConditions.elementToBeClickable(submit_btn));
		submit_btn.click();
		System.out.println("Order Place Sucessfully");
	}

}
