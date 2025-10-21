package cognizant.com.seleniumpractice;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;

public class LoginPage {
	@Test 
	

	public static void loginPageMethod() {
	WebDriver driver = new EdgeDriver();
	driver.get("https://training-support.net/webelements/dynamic-attributes");
	driver.findElement(By.xpath("//input[@placeholder='FullName']")).sendKeys("Hema");
	driver.findElement(By.xpath("//input[@placeholder='email']")).sendKeys("2437835@cognizant.com");
    driver.findElement(By.xpath("//input[@placeholder='eventDate']")).sendKeys("20-09-2025");
	driver.findElement(By.xpath("//textarea[@plceholder='Additional Details']")).sendKeys("None");
    driver.findElement(By.xpath("//button[text()='Submit']")).click();	
		

	}

}
