import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class AmazonWatchTest {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        try {
            driver.get("https://www.amazon.in");

            WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("field-keywords")));
            searchBox.sendKeys("Wrist Watches", Keys.ENTER);
            Thread.sleep(5000); // Step 1: 5 sec wait as per requirement

            driver.findElement(By.xpath("(//a[@class='a-link-normal s-navigation-item']//span)[3]")).click();
            Thread.sleep(3000);
            driver.findElement(By.xpath("//span[text()='Leather']")).click();
            Thread.sleep(3000);
            driver.findElement(By.xpath("//a[contains(@class, 's-navigation-item')]//span[text()='Titan']")).click();

            boolean found = false;
            while (!found) {
                try {
                    WebElement disc = driver.findElement(By.xpath("//span[text()='Discount']"));
                    if (disc.isDisplayed()) {
                        found = true;
                        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", disc);
                    }
                } catch (Exception e) {
                    js.executeScript("window.scrollBy(0, 500)");
                    Thread.sleep(1000);
                }
            }

            driver.findElement(By.xpath("//span[text()='25% Off or more']")).click();
            Thread.sleep(5000);

            js.executeScript("window.scrollBy(0, 500)");
            driver.findElement(By.xpath("//span[normalize-space(text())='₹6,000 - ₹8,300']")).click();
            Thread.sleep(5000);


            WebElement firstProd = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("(//div[@data-component-type='s-search-result'])[1]")
            ));

            String price = firstProd.findElement(By.className("a-price-whole")).getText();

            String mrp = firstProd.findElement(By.xpath(".//span[@class='a-price a-text-price']/span[@class='a-offscreen']")).getAttribute("textContent");

            String discount = firstProd.findElement(By.xpath(".//span[contains(text(), 'off')]")).getText();

            System.out.println("\n**************************************");
            System.out.println("FINAL SEARCH RESULT (FIRST PRODUCT):");
            System.out.println("Current Price : ₹" + price);
            System.out.println("Original MRP  : " + mrp);
            System.out.println("Discount %    : " + discount);
            System.out.println("**************************************\n");

        } catch (Exception e) {
            System.out.println("Error found: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}