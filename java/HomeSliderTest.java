import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class HomeSliderTest {
    ChromeDriver driver;
    WebDriverWait wait;


    @BeforeMethod
    void setup()
    {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.nopcommerce.com/");
        wait = new WebDriverWait(driver , Duration.ofSeconds(10));



    }
    @Test
    public void Slider_Nokia() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        List<WebElement> sliders = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("a.nivo-imageLink")));

        sliders.get(0).click();

        wait.until(ExpectedConditions.urlContains("nokia-lumia-1020"));

        String actualURL = driver.getCurrentUrl();
        String expectedURL = "https://demo.nopcommerce.com/nokia-lumia-1020";

        Assert.assertEquals(actualURL, expectedURL, "URL is incorrect for Nokia slider");
    }


    @Test (dependsOnMethods = {"Slider_Nokia"})
    public void Slider_iphone16() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));


        List<WebElement> sliders = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("a.nivo-imageLink")));


        sliders.get(1).click();

        wait.until(ExpectedConditions.urlContains("iphone-6"));


        String actualURL = driver.getCurrentUrl();


        String expectedURL = "https://demo.nopcommerce.com/iphone-6";


        Assert.assertEquals(actualURL, expectedURL, "iPhone slider did not redirect to the expected page!");
    }
    @AfterMethod
    void claen()
    {
        driver.quit();
    }
}
