import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.Arrays;
import java.util.List;

public class SearchTest {
    ChromeDriver driver;
    @BeforeMethod
    void setup()
    {
        driver = new ChromeDriver();
        driver.get("https://demo.nopcommerce.com/");
    }
    @Test
    public void search_prudactnmae() throws InterruptedException {
        SoftAssert softAssert = new SoftAssert();
        String[] productNames = {"book", "laptop", "nike"};

        for (String name : productNames) {
            WebElement searchBox = driver.findElement(By.id("small-searchterms"));
            searchBox.clear();
            searchBox.sendKeys(name);

            WebElement searchButton = driver.findElement(By.cssSelector("button[type='submit']"));
            searchButton.click();

            Thread.sleep(1000);

            String currentUrl = driver.getCurrentUrl();
            softAssert.assertTrue(currentUrl.contains("search?q="), "URL is incorrect for search: " + name);

            List<WebElement> products = driver.findElements(By.cssSelector(".product-item"));
            softAssert.assertTrue(products.size() > 0, "No search results found for: " + name);

            for (WebElement product : products) {
                String productText = product.getText().toLowerCase();
                softAssert.assertTrue(productText.contains(name.toLowerCase()),
                        "Result does not contain search word: " + name + ". Actual: " + productText);
            }

            driver.get("https://demo.nopcommerce.com/");
        }

        softAssert.assertAll();
    }
    @Test(dependsOnMethods = {"search_prudactnmae"})
    public void search_SKU() throws InterruptedException {
        List<String> skus = Arrays.asList("SCI_FAITH", "APPLE_CAM", "SF_PRO_11");

        for (String sku : skus) {

            WebElement searchBox = driver.findElement(By.id("small-searchterms"));
            searchBox.clear();
            searchBox.sendKeys(sku);
            driver.findElement(By.cssSelector("button[type='submit']")).click();
            Thread.sleep(1000);


            List<WebElement> results = driver.findElements(By.cssSelector("h2.product-title a"));
            Assert.assertTrue(results.size() > 0, "No product found for SKU: " + sku);
            results.get(0).click();
            Thread.sleep(1000);


            WebElement skuElement = driver.findElement(By.cssSelector(".sku span.value"));
            String actualSKU = skuElement.getText();


            Assert.assertTrue(actualSKU.contains(sku), "Expected SKU to contain: " + sku + ", but found: " + actualSKU);


            driver.navigate().to("https://demo.nopcommerce.com/");
        }
    }
    @AfterMethod
    void clean()
    {
        driver.quit();
    }
}
