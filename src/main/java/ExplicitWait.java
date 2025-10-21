import java.time.Duration;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.chrome.ChromeDriver;
public class ExplicitWait {
	
	@Test
	
	public void explicit() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://training-support.net/webelements/dynamic-content");
	    driver.findElement(By.id("genButton")).click();
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	    wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("word"),"porch"));
	    String reqText = driver.findElement(By.id("word")).getText();
	    System.out.println(reqText);
	    
	}

}
