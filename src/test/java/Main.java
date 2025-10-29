import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Main {

    public static WebElement waitForElement(WebDriverWait wait, By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            driver.manage().window().maximize();

            driver.get("http://the-internet.herokuapp.com/dynamic_controls");

            WebElement enableButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Enable']")));
            enableButton.click();

            WebElement message = waitForElement(wait, By.id("message"));
            WebElement inputField = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//form[@id='input-example']/input")));

            if (inputField.isEnabled() && message.getText().equals("It's enabled!")) {
                System.out.println("შეყვანის ველი გააქტიურდა და ტექსტი ჩანს");
            } else {
                System.out.println("შეყვანის ველი ან არ არის აქტიური, ან ტექსტი არ ემთხვევა");
            }

            WebElement updatedButton = waitForElement(wait, By.xpath("//form[@id='input-example']/button"));
            if (updatedButton.getText().equals("Disable")) {
                System.out.println("ღილაკის ტექსტი წარმატებით შეიცვალა");
            } else {
                System.out.println("ღილაკის ტექსტი არ შეცვლილა სწორად");
            }

            inputField.sendKeys("Bootcamp");
            inputField.clear();

            driver.get("http://the-internet.herokuapp.com/drag_and_drop");

            WebElement columnA = waitForElement(wait, By.id("column-a"));
            WebElement columnB = waitForElement(wait, By.id("column-b"));

            int aY = columnA.getLocation().getY();
            int bY = columnB.getLocation().getY();

            if (aY == bY) {
                System.out.println("სვეტები A და B წარმატებით არიან გასწორებული");
            } else {
                System.out.println("სვეტები A და B არ არიან სწორად გასწორებული");
            }

        } catch (Exception e) {
            System.out.println("დაფიქსირდა შეცდომა: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
