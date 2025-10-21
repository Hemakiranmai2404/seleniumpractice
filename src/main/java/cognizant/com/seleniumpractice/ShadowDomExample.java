package cognizant.com.seleniumpractice;

import org.junit.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class ShadowDomExample {
	@Test
	

	public void shadowExample () {
		WebDriver driver = new ChromeDriver();
		driver.get("https://shop.polymer-project-org/");
		WebElement parent = driver.findElement(By.xpath("//shop-app"));
		SearchContext context = parent.getShadowRoot();
		WebElement element = context.findElement(By.cssSelector("iron-pages > shop-home"));
		SearchContext searchOne = element.getShadowRoot();
		searchOne.findElement(By.cssSelector("div:nth-of-type(1) >shop-button > a")).click();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement ele = (WebElement) js.executeScript("return document.querySelector('shop-app')."
				+ "shadowRoot.querySelector('iron-pages')"
				+ ".querySelector('shop-home')."
				+ "shadowRoot.querySelector('div:nth-of-type(1) > shop-button > a')");
		ele.click();
		
		
		
	}
	
	@Test 
	public void alerts() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://training-support.net/webelements/alerts");
		driver.findElement(By.id("simple")).click();
		Alert alert = driver.switchTo().alert();
		Thread.sleep(2000);
		alert.dismiss();
	}

}


 
		
		
		
		
	
