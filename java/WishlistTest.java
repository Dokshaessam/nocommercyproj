import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.List;

public class WishlistTest {
    ChromeDriver driver ;
    WebDriverWait wait;
    SoftAssert soft ;

    @BeforeMethod
    void setup()
    {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver , Duration.ofSeconds(10));
        soft = new SoftAssert();

    }
    @Test
    void addtowishlist()
    {
        driver.get("https://demo.nopcommerce.com/");

        List<WebElement> wishlistButton = driver.findElements(By.xpath("//button[contains(@class,'button-2 add-to-wishlist-button')]"));
        wishlistButton.get(2).click();
        WebElement successMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.bar-notification.success")));
        String actualMsg = successMsg.getText().trim();
        soft.assertTrue(actualMsg.contains("The product has been added to your wishlist"),
                " : " + actualMsg);

        String bgColor = successMsg.getCssValue("background-color");

        soft.assertEquals(bgColor, "rgba(75, 176, 122, 1)",
                " : " + bgColor);
        soft.assertAll();












    }
}
