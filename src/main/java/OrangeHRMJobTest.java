import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.List;

public class OrangeHRMJobTest {

    public static void main(String[] args) {
        WebDriver driver = null;

        try {           
            driver = new ChromeDriver();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            driver.manage().window().maximize();          
            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
         
            WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
            WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
            WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));
            System.out.println("Login button enabled: " + loginButton.isEnabled());

            username.sendKeys("Admin");
            password.sendKeys("admin123");
            loginButton.click();


            wait.until(ExpectedConditions.urlContains("dashboard"));
            String currentUrl = driver.getCurrentUrl();
            System.out.println("Current URL: " + currentUrl);
            if (currentUrl.contains("dashboard")) {
                System.out.println("Dashboard loaded successfully.");
            }
            
            WebElement adminTab = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Admin']")));
            adminTab.click();

            WebElement jobMenu = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Job ']")));
            jobMenu.click();

            WebElement jobTitlesOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Job Titles']")));
            jobTitlesOption.click();

           
            List<WebElement> jobList = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='oxd-table-body']/div")));
            System.out.println("Number of jobs listed: " + jobList.size());

           
            WebElement addButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Add']")));
            addButton.click();

            WebElement jobTitleField = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//label[text()='Job Title']/following::input[1]")));
            jobTitleField.sendKeys("Automation Tester");

            WebElement saveButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Save']")));
            saveButton.click();

            System.out.println("Job title 'Automation Tester' added successfully.");

           
            WebElement profileIcon = wait.until(ExpectedConditions.elementToBeClickable(By.className("oxd-userdropdown-icon")));
            profileIcon.click();

            WebElement logoutButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Logout']")));
            logoutButton.click();

            System.out.println("Logged out successfully.");

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            e.printStackTrace();
        } finally {
            
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
    
