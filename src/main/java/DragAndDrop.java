
import org.junit.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
public class DragAndDrop {
	
	@Test    
	public void dragAndDrop() {
		WebDriver driver = new FirefoxDriver();
		driver.get("https://training-support.net/webelements/drag-drop");
		driver.manage().window().maximize();
		//ball or source
		WebElement ball = driver.findElement(By.id("ball"));
		int ballWidth = ball.getLocation().getX();
		int ballHeight = ball.getLocation().getY();
		//drop zone one or target
		WebElement targetOne = driver.findElement(By.id("dropzone1"));
		int targetWidth = targetOne.getLocation().getX();
		int targetHeight = targetOne.getLocation().getY();
		
		int xOffSet = targetWidth - ballWidth;
		int yOffSet = targetHeight - ballHeight;
		
		WebElement targetTwo = driver.findElement(By.id("dropzone2"));
		int targetWidth2 = targetTwo.getLocation().getX();
		int targetHeight2 = targetTwo.getLocation().getY();

		//off set
		int xOffSet2 = targetWidth2 - targetWidth;
		int yOffSet2 = targetHeight2 - targetHeight;
		//actions class
		Actions actions = new Actions(driver);
		actions.clickAndHold(ball).moveByOffset(xOffSet, yOffSet).moveByOffset(xOffSet2, yOffSet2).release().perform();
	}
}