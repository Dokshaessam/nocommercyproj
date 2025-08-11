import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class LoginTest {
    ChromeDriver driver;




    @BeforeMethod
    void stup()
    {
        driver = new ChromeDriver();
        driver.get("https://demo.nopcommerce.com/login?returnUrl=%2F");
    }
    @Test
    void login()
    {
        driver.findElement(By.cssSelector("a[href=\"/login?returnUrl=%2F\"]")).click();
        driver.findElement(By.id("Email")).sendKeys("test@gmail.com");
        driver.findElement(By.className("password")).sendKeys("dok55555");
        driver.findElement(By.name("RememberMe")).click();
        driver.findElement(By.className("login-button")).click();
        boolean x = driver.findElement(By.cssSelector("img[class=\"slider-img\"]")).isDisplayed();
        SoftAssert soft = new SoftAssert();
        soft.assertTrue(x);
        soft.assertAll();
    }
    @Test (dependsOnMethods = {"login"})
    void invalid_login()
    {
        driver.findElement(By.cssSelector("a[href=\"/login?returnUrl=%2F\"]")).click();
        driver.findElement(By.id("Email")).sendKeys("wrong@gmail.com");
        driver.findElement(By.className("password")).sendKeys("dok");
        driver.findElement(By.name("RememberMe")).click();
        driver.findElement(By.className("login-button")).click();
        boolean y = driver.findElement(By.className("message-error")).isDisplayed();
        SoftAssert ast = new SoftAssert();
        ast.assertTrue(y);
        ast.assertAll();
    }



    @AfterMethod
    void clean()
    {
        driver.quit();
    }
}
