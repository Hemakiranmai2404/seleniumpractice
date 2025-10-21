import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.io.File;
import java.time.Duration;
import java.util.List;

public class IshaHomes {

    static WebDriver driver;
    static WebDriverWait wait;

    public static void main(String[] args) {
        driver = new ChromeDriver(); // Selenium Manager handles driver
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            launchApplication();
            handlePopups();
            navigateToCompletedProjects();
            extractProjectNames();
            navigateToReliableProjectPage();
            clickEnquireNow();
            verifyContactInfoAndEmail();
            captureScreenshot("IshaHomes_EnquiryPage.png");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }

    static void launchApplication() {
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://ishahomes.com");
        System.out.println("Launched Isha Homes website.");
    }

    static void handlePopups() {
        try {
            WebElement popupClose = driver.findElement(By.cssSelector(".popup-close, .chat-close"));
            popupClose.click();
            System.out.println("Popup closed.");
        } catch (Exception e) {
            System.out.println("No popup found.");
        }
    }

    static void navigateToCompletedProjects() {
        try {
            driver.navigate().to("https://ishahomes.com/property/");
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(@class,'property')]")));
            System.out.println("Navigated to Completed Projects page.");
        } catch (Exception e) {
            System.out.println("Completed Projects page not found.");
        }
    }

    static void extractProjectNames() {
        List<WebElement> projects = driver.findElements(By.xpath("//div[contains(@class,'property')]//h2"));
        System.out.println("Total Completed Projects Found: " + projects.size());

        System.out.println("First Five Completed Projects:");
        for (int i = 0; i < Math.min(5, projects.size()); i++) {
            try {
                String name = projects.get(i).getText();
                System.out.println((i + 1) + ". " + (name.isEmpty() ? "[No Title Found]" : name));
            } catch (Exception e) {
                System.out.println((i + 1) + ". [No Title Found]");
            }
        }
    }

    static void navigateToReliableProjectPage() {
        driver.navigate().to("https://ishahomes.com/property/isha-gateway/");
        System.out.println("Navigated to Isha Gateway project page.");
    }

    static void clickEnquireNow() {
        try {
            WebElement enquireNowBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//a[contains(text(),'Enquire Now') or contains(@href,'enquire')]")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", enquireNowBtn);
            wait.until(ExpectedConditions.elementToBeClickable(enquireNowBtn)).click();
            System.out.println("Clicked Enquire Now button.");
        } catch (Exception e) {
            System.out.println("Enquire Now button not found.");
        }
    }

    static void verifyContactInfoAndEmail() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[contains(text(),'Contact')]")));
            System.out.println("Contact Info section is displayed.");
        } catch (Exception e) {
            System.out.println("Contact Info section not found.");
        }

        try {
            WebElement emailElement = driver.findElement(By.xpath("//a[contains(@href,'mailto')]"));
            String email = emailElement.getText();
            System.out.println("Contact Email: " + email);
        } catch (Exception e) {
            System.out.println("Email address not found.");
        }
    }

    static void captureScreenshot(String fileName) {
        try {
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destination = new File(fileName);
            org.openqa.selenium.io.FileHandler.copy(screenshot, destination);
            System.out.println("Screenshot saved to: " + destination.getAbsolutePath());
        } catch (Exception e) {
            System.out.println("Failed to capture screenshot.");
        }
    }
}