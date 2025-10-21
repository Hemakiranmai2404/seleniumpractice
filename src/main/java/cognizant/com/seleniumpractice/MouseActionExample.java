package cognizant.com.seleniumpractice;

import org.jnuit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
 
public class MouseActionExample {
	
	
	
    @Test 
	public void mouseActions() throws InterruptedException {
		WebDriver driver = new FirefoxDriver();
		driver.get("https://training-support.net/webelements/drag-drop");
		driver.manage().window().maximize();
		Actions actions = new Actions(driver);
		WebElement inputElement1 = driver.findElement(By.id("ball"));
		WebElement inputElement2 = driver.findElement(By.id("dropzone1"));
		WebElement inputElement3 = driver.findElement(By.id("dropzone2"));
		actions.dragAndDrop(inputElement1, inputElement2).dragAndDrop(inputElement1, inputElement3).perform();
		
	}
}
 
 