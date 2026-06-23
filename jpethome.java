package Demowebshop;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class jpethome {
	
	WebDriver driver;
	WebDriverWait wait;
	public jpethome(WebDriver driver){
		this.driver= driver;
		PageFactory.initElements(driver,this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	@FindBy(linkText = "Sign In") WebElement btn_signIn;
	@FindBy(xpath= "//button[text()=\"Login\"]") WebElement btn_login;

	public void goToSignPage() {
		wait.until(ExpectedConditions.elementToBeClickable(btn_signIn));
		btn_signIn.click();
	}
	public void login() throws InterruptedException {
//		Thread.sleep(1000);
		wait.until(ExpectedConditions.elementToBeClickable(btn_login));
		btn_login.click();
	}

}
