package tests.ui;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

public class UITests extends BaseTest {

    @Test
    public void searchProductTest() {

        driver.get("https://automationexercise.com");

        HomePage homePage = new HomePage(driver);

        homePage.searchProduct("Tshirt");

        Assert.assertTrue(driver.getPageSource().contains("Tshirt"));
    }

    @Test
    public void verifyTitleTest() {

        driver.get("https://automationexercise.com");

        String title = driver.getTitle();

        Assert.assertTrue(title.contains("Automation"));
    }

    @Test
    public void verifyProductsPageTest() {

        driver.get("https://automationexercise.com");

        HomePage homePage = new HomePage(driver);

        homePage.openProductsPage();

        Assert.assertTrue(driver.getCurrentUrl().contains("products"));
    }
}