package Demowebshop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Demowebshoploginpage {
	WebDriver driver;
	public Demowebshoploginpage(WebDriver driver) {
		this.driver=driver;
	}
	By useremail=By.id("Email");
	By userpassword=By.id("Password");
	By login=By.xpath("//input[@value=\"Log in\"]");
	
	
	public WebElement useremail() {
		return driver.findElement(useremail);
	}
	public WebElement userpassword() {
		return driver.findElement(userpassword);
	}
	public WebElement login() {
		return driver.findElement(login);
	}

}
