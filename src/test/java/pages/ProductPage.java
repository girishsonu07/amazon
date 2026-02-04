package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {

    WebDriver driver;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    By productTitle = By.id("productTitle");
    By productPrice = By.cssSelector("span.a-price-whole");
    By addToCart = By.id("add-to-cart-button");
    By cartCount = By.id("nav-cart-count");

    public boolean isTitleDisplayed() {
        return driver.findElement(productTitle).isDisplayed();
    }

    public boolean isPriceDisplayed() {
        return driver.findElements(productPrice).size() > 0;
    }


    public void addToCart() {
        driver.findElement(addToCart).click();
    }

    public boolean isCartUpdated() {
        return driver.getPageSource().contains("Added to Cart")
            || driver.findElements(cartCount).size() > 0;
    }


}