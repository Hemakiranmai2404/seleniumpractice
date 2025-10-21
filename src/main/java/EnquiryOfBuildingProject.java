import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class EnquiryOfBuildingProject {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.manage().window().maximize();

        try {
            // 1. Open site
            driver.get("https://ishahomes.com/isha-majestica/");

            // 2. Get project highlights
            List<WebElement> highlights = driver.findElements(
                By.xpath("//h2 | //h3 | //strong")
            );

            System.out.println("Project Highlights:");
            int count = 0;
            for (WebElement element : highlights) {
                String text = element.getText().trim();
                if (!text.isEmpty()) {
                    count++;
                    System.out.println(count + ". " + text);
                    if (count == 5) break;
                }
            }

            // 3. Click Enquire Now
            WebElement enquireNowBtn = wait.until(ExpectedConditions
                    .elementToBeClickable(By.xpath("//a[text()='ENQUIRE NOW']")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", enquireNowBtn);
            enquireNowBtn.click();

            // 4. Verify Contact Info
            WebElement contactInfo = wait.until(ExpectedConditions
                    .visibilityOfElementLocated(By.xpath("//*[contains(text(),'GET IN TOUCH')]")));
            System.out.println("Contact Info Section: " + contactInfo.getText());

            // 5. Get Email
            WebElement emailElement = driver.findElement(By.xpath("//a[contains(@href,'mailto')]"));
            System.out.println("Contact Email: " + emailElement.getText());

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}