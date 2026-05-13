import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Tema5 {

    @Test
    public static void categoryName() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://practicesoftwaretesting.com/");

        Thread.sleep(3000);

        // Accesează o categorie de produse
        WebElement categories = driver.findElement(By.xpath("//*[@data-test='nav-categories']"));
        categories.click();

        Thread.sleep(2000);

        // Accesează Hand Tools
        WebElement handTools = driver.findElement(By.xpath("//*[@data-test='nav-hand-tools']"));
        handTools.click();

        Thread.sleep(3000);

        // Selectează primul brand disponibil
        WebElement brandCheckbox = driver.findElement(By.xpath("(//input[@name='brand_id'])[1]"));

        Actions actions = new Actions(driver);
        actions.moveToElement(brandCheckbox).perform();
        Thread.sleep(500);
        brandCheckbox.click();

        Thread.sleep(2000);
        driver.quit();
    }
}