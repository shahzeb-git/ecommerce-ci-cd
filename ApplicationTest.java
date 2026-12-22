package tests;

import java.nio.file.Path;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.*;

public class ApplicationTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");

        driver = new ChromeDriver(options);

        String url = Path.of(
            "src/main/resources/index.html"
        ).toAbsolutePath().toUri().toString();

        driver.get(url);
    }

    @Test
    public void verifyApplicationTitle() {

        Assert.assertEquals(
            driver.getTitle(),
            "E-Commerce Demo"
        );
    }

    @Test
    public void verifyAddToCartButton() {

        Assert.assertTrue(
            driver.findElement(
                By.id("addToCart")
            ).isDisplayed()
        );
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}