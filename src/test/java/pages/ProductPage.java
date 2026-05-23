package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {

    WebDriver driver;
    WebDriverWait wait;

    public ProductPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    By addToCartButton = By.id("btn-add-to-cart");
    By cartQuantity = By.cssSelector(".cart-quantity");

    public void addProductToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
    }

    public boolean isProductAddedToCart() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartQuantity)).isDisplayed();
    }
}