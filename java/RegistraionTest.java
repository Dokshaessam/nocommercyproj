import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RegistraionTest {
    ChromeDriver driver;

    @BeforeMethod
    void setup() {
        driver = new ChromeDriver();
        driver.get("https://demo.nopcommerce.com/)");
    }

    @Test
    void Register() {
        driver.findElement(By.cssSelector("a[href=\"/register?returnUrl=%2Fpage-not-found\"]")).click();
        driver.findElement(By.id("gender-male")).click();
        driver.findElement(By.id("FirstName")).sendKeys("Mohamed");
        driver.findElement(By.id("LastName")).sendKeys("Essam");
        driver.findElement(By.id("Email")).sendKeys("test@gmail.com");
        driver.findElement(By.id("Company")).sendKeys("Route Academy");
        driver.findElement(By.name("Password")).sendKeys("dok55555");
        driver.findElement(By.id("ConfirmPassword")).sendKeys("dok55555");
        driver.findElement(By.id("register-button")).click();
        boolean x = driver.findElement(By.className("result")).isDisplayed();
        Assert.assertTrue(x);
        driver.findElement(By.cssSelector("a[href=\"/page-not-found\"]")).click();


    }
    @AfterMethod
    void clean()
    {
        driver.quit();
    }
}
