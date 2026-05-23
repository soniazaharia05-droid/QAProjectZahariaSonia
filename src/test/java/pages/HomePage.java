package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Open products page
    public void openProductsPage() {

        // Accept cookies if popup appears
        try {
            WebElement acceptCookies = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.cssSelector(".fc-button.fc-cta-consent")
                    )
            );

            acceptCookies.click();

        } catch (Exception e) {
            System.out.println("Cookie popup not displayed.");
        }

        // Click Products button
        WebElement productsButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[@href='/products']")
                )
        );

        productsButton.click();
    }

    // Search for a product
    public void searchProduct(String productName) {

        openProductsPage();

        WebElement searchInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("input")
                )
        );

        searchInput.sendKeys(productName);
    }

    // Get products list
    public List<WebElement> getProducts() {

        return wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.cssSelector(".card")
                )
        );
    }

    // Get page title
    public String getPageTitle() {
        return driver.getTitle();
    }
}
