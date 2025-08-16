package tasks;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task11 {
	public static void main(String args[]) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().
		implicitlyWait(Duration.ofMillis(1000));
		driver.get("https://opensource-demo.orangehrmlive.com/");
		
		WebElement username = driver.findElement(By.name("username"));
		username.sendKeys("Admin");
		
		WebElement password = driver.findElement(By.name("password"));
		password.sendKeys("admin123");
		
		WebElement login = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button"));
		login.click();
		
		List<WebElement> link = driver.findElements(By.tagName("a"));
		
		System.out.println("Total hyperlinks on dashboard : " + link.size());
		
		for(WebElement links : link ) {
			String text = links.getText();
			String href = links.getAttribute("href");
			System.out.println("Link text : " + " || URL  : " + href);
		}
		
		//driver.quit();
		
	}
}
