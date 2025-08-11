import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class FollowUsTest {
    ChromeDriver driver;
    WebDriverWait wait;



    @BeforeMethod
    void setup()
    {
        driver =  new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.nopcommerce.com/");
        wait = new WebDriverWait(driver , Duration.ofSeconds(10));

    }

    @Test
    public void Facebook_Link() {
        String originalWindow = driver.getWindowHandle();
        driver.findElement(By.cssSelector("a[href=\"https://www.facebook.com/nopCommerce\"]")).click();

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(driver -> driver.getWindowHandles().size() > 1);

        for (String window : driver.getWindowHandles()) {
            if (!window.equals(originalWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("facebook.com"));

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.facebook.com/nopCommerce");

        driver.close();
        driver.switchTo().window(originalWindow);
    }

    @Test
    public void verifyTwitterLink() {
        String originalWindow = driver.getWindowHandle();
        driver.findElement(By.cssSelector("a[href=\"https://www.facebook.com/nopCommerce\"]")).click();

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(driver -> driver.getWindowHandles().size() > 1);

        for (String window : driver.getWindowHandles()) {
            if (!window.equals(originalWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("twitter.com"));

        Assert.assertEquals(driver.getCurrentUrl(), "https://twitter.com/nopCommerce");

        driver.close();
        driver.switchTo().window(originalWindow);
    }

    @Test
    public void verifyRSSLink_ShouldFail() {
        driver.findElement(By.cssSelector("a[href=\"/news/rss/1\"]")).click();

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("rss"));

        // Expected URL is Wrong and move to another page
        Assert.assertEquals(driver.getCurrentUrl(), "https://demo.nopcommerce.com/new-online-store-is-open");
    }

    @Test
    public void verifyYouTubeLink() {
        String originalWindow = driver.getWindowHandle();
        driver.findElement(By.cssSelector("a[href=\"https://www.youtube.com/user/nopCommerce\"]")).click();

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(driver -> driver.getWindowHandles().size() > 1);

        for (String window : driver.getWindowHandles()) {
            if (!window.equals(originalWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("youtube.com"));

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.youtube.com/user/nopCommerce");

        driver.close();
        driver.switchTo().window(originalWindow);
    }
    @Test
    public void instegram_link() {
        String originalWindow = driver.getWindowHandle();
        driver.findElement(By.cssSelector("a[href=\"https://www.instagram.com/nopcommerce_official\"]")).click();

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(driver -> driver.getWindowHandles().size() > 1);

        for (String window : driver.getWindowHandles()) {
            if (!window.equals(originalWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("instagram.com"));

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.instagram.com/nopcommerce_official/#");

        driver.close();
        driver.switchTo().window(originalWindow);

    }
    @AfterMethod
    void clean()
    {
        driver.quit();
    }
}
