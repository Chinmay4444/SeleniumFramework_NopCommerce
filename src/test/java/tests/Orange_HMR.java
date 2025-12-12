package tests;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Orange_HMR {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		String parentid = driver.getWindowHandle();
		driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		
		Set<String> allwindow=driver.getWindowHandles();
		
		for(String windows: allwindow)
		{
			if(!windows.equals(parentid))
			{
				driver.switchTo().window(windows);
				driver.findElement(By.name("EmailHomePage")).sendKeys("1234");
				driver.findElement(By.name("EmailHomePage")).click();
			}
			
		}
		
		
		

	}

}
