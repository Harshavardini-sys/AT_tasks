package tasks;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Task15 {
	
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
    
    WebElement PIM = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[2]/a"));
    PIM.click();
    
    WebElement AddEmp = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[1]/button"));
    AddEmp.click();
    
    WebElement EmpFirstName = driver.findElement(By.name("firstName"));
    EmpFirstName.sendKeys("alex");
    
    WebElement EmpLastName = driver.findElement(By.name("lastName"));
    EmpLastName.sendKeys("adams");
    
    WebElement EmpID = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[1]/div[2]/div/div/div[2]/input"));
    EmpID.clear();
    EmpID.sendKeys("888");
    
    WebElement img = driver.findElement(By.xpath("//input[@type='file']"));
    img.sendKeys("C:\\Users\\sande\\Downloads\\download_optimized.jpg");
    
    WebElement SaveEmp = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/button[2]"));
    SaveEmp.click();
    
   
    driver.findElement(By.xpath("//a[text()='Employee List']")).click();
    
    driver.findElement(By.xpath("//label[text()='Employee Name']/../following-sibling::div//input"))
    .sendKeys("alex adams");
    
    driver.findElement(By.xpath("//button[@type='submit']")).click();
    
    List<WebElement> row = driver.findElements(By.xpath("//div[@class='oxd-table-body']//div[@role='row']"));
    
    boolean found = false;
    
    for(WebElement rows : row ) {
    	if(rows.getText().contains("alex")) {
    		found = true;
    		break;
    	}
    }
    
    if(found == true) {
    	System.out.println("pass");
    }
    else {
    	System.out.println("fail");
    }

    driver.quit();
}
}
