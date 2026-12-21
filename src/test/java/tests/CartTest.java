package tests;

import java.nio.file.Path;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest {

    @Test
    public void verifyAddToCart() {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");

        WebDriver driver = new ChromeDriver(options);

        try {

            String url = Path.of(
                "src/main/resources/index.html"
            ).toAbsolutePath().toUri().toString();

            driver.get(url);

            driver.findElement(
                By.id("addToCart")
            ).click();

            String actualMessage = driver.findElement(
                By.id("message")
            ).getText();

            Assert.assertEquals(
                actualMessage,
                "Item added to cart"
            );

        } finally {
            driver.quit();
        }
    }
}