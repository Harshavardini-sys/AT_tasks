package tasks;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Task14 {

	public static void main(String[] args) {
		WebDriver driver = new FirefoxDriver();

        driver.get("https://opensource-demo.orangehrmlive.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(1000));
        
        WebElement username = driver.findElement(By.name("username"));
        username.sendKeys("Admin");
        

        WebElement password = driver.findElement(By.name("password"));
        password.sendKeys("admin123");


        WebElement loginButton = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button"));
        loginButton.click();
        
        WebElement Search = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/div/div/input"));
        Search.sendKeys("Admin");
        
       driver.quit();
	}
	
}
