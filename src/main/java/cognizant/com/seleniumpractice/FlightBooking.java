package cognizant.com.seleniumpractice;


import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
 
public class FlightBooking {
 
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new EdgeDriver();
 
        driver.manage().window().maximize();
 
        driver.get("https://www.goibibo.com/");
 
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
 
        // Close login popup if present
        try {
            WebElement popup = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("span.logSprite.icClose")));
            popup.click();
        } catch (Exception e) {
            System.out.println("No login popup displayed.");
        }
 
        // Wait for "From" input box
        WebElement fromField = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[contains(@placeholder,'From')]")));
        fromField.click();
        fromField.sendKeys("Hyderabad");
 
        // Wait for suggestions to appear
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[contains(@id,'react-autosuggest')]//li")));
        List<WebElement> fromSuggestions = driver.findElements(By.xpath("//ul[contains(@id,'react-autosuggest')]//li"));
        for (WebElement suggestion : fromSuggestions) {
            if (suggestion.getText().toLowerCase().contains("hyderabad")) {
                suggestion.click();
                break;
            }
        }
 
        // Wait for "To" input box
        WebElement toField = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[contains(@placeholder,'To')]")));
        toField.click();
        toField.sendKeys("Kurnool");
 
        // Wait for suggestions
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[contains(@id,'react-autosuggest')]//li")));
        List<WebElement> toSuggestions = driver.findElements(By.xpath("//ul[contains(@id,'react-autosuggest')]//li"));
        for (WebElement suggestion : toSuggestions) {
            if (suggestion.getText().toLowerCase().contains("kurnool")) {
                suggestion.click();
                break;
            }
        }
 
        System.out.println("From and To cities selected. Please click SEARCH FLIGHTS manually.");
    }
}


