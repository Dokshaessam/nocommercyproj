import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.List;

public class item_in_wishlist {
    ChromeDriver driver;
    WebDriverWait wait;
    SoftAssert soft;

@AfterMethod
   void setup()
{
    driver = new ChromeDriver();
    driver.manage().window().maximize();
    wait = new WebDriverWait(driver , Duration.ofSeconds(10));
    soft = new SoftAssert();

}
@Test
    void iteminwishlist()
{
    driver.get("https://demo.nopcommerce.com/");
    List<WebElement> wishlistButton = driver.findElements(By.xpath("//button[contains(@class,'button-2 add-to-wishlist-button')]"));
    wishlistButton.get(2).click();
    wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.bar-notification.success")));
    driver.findElement(By.className("wishlist-label")).click();

    WebElement qtyInput = driver.findElement(By.cssSelector("input.qty-input"));


    String qtyValue = qtyInput.getAttribute("value");


    int qty = Integer.parseInt(qtyValue);
    soft.assertTrue(qty > 0, "❌ المنتج مش موجود في الـ wishlist. القيمة: " + qty);


    soft.assertAll();

}
}
