import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.temporal.ChronoField;
import java.util.List;

public class CurrenciesTest {
    ChromeDriver driver;
    @BeforeMethod
    void setup()
    {
        driver = new ChromeDriver();
        driver.get("https://demo.nopcommerce.com/");
    }

    @Test
    void Currency() {


        Select select = new Select(driver.findElement(By.id("customerCurrency")));
        select.selectByIndex(1);

        List<WebElement> prices = driver.findElements(By.className("price.actual-price"));

        for (WebElement price : prices) {
            String priceText = price.getText();
            System.out.println("Price text: " + priceText);


            Assert.assertTrue(priceText.contains("€"), "Price does not contain € symbol: " + priceText);

        }

    }
    @AfterMethod
    void clean()
    {
        driver.quit();
    }
}
