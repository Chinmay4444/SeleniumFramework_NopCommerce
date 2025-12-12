package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import org.testng.annotations.TestInstance;

public class LoginPage {
	
	private WebDriver driver;
	
	private By UsernameTextbox=By.id("Email");
	private By passwordTextbox=By.id("Password");
	private By loginButton=By.xpath("//button[text()='Log in']");
	
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public void enterusername(String username)
	{
		driver.findElement(UsernameTextbox).clear();
		driver.findElement(UsernameTextbox).sendKeys(username);
	}
	
	public void enterpassword(String password)
	{
		driver.findElement(passwordTextbox).clear();
		driver.findElement(passwordTextbox).sendKeys(password);
	}
	
	public void clickLoginButton()
	{
		driver.findElement(loginButton).click();
	}

}
