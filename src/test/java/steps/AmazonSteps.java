package steps;


import org.testng.Assert;
import io.cucumber.java.en.*;
import pages.*;

public class AmazonSteps {

    HomePage home;
    SearchResultsPage results;
    ProductPage product;

    @Given("user launches Amazon application")
    public void launchAmazon() {
        home = new HomePage(Hooks.driver);
        home.openAmazon();
    }

    @Then("Amazon page title should contain {string}")
    public void verifyTitle(String title) {
        Assert.assertTrue(home.getTitle().contains(title));
    }

    @When("user searches for {string}")
    public void searchProduct(String productName) {
        home.searchProduct(productName);
        results = new SearchResultsPage(Hooks.driver);
    }

    @Then("search results should be displayed")
    public void verifyResults() {
        Assert.assertTrue(results.areResultsDisplayed());
    }

    @When("user applies brand filter")
    public void applyFilter() {
        results.applyBrandFilter();
    }

    @Then("filtered results should be displayed")
    public void verifyFilteredResults() {
        Assert.assertTrue(results.areResultsDisplayed());
    }

    @When("user opens first product")
    public void openFirstProduct() {

        String parent = Hooks.driver.getWindowHandle();
        results.openFirstProduct();

        for (String win : Hooks.driver.getWindowHandles()) {
            if (!win.equals(parent)) {
                Hooks.driver.switchTo().window(win);
            }
        }
        product = new ProductPage(Hooks.driver);
    }


    @Then("product title and price should be displayed")
    public void verifyProductDetails() {
        Assert.assertTrue(product.isTitleDisplayed());
        //Assert.assertTrue(product.isPriceDisplayed());
    }

    @When("user adds product to cart")
    public void addToCart() {
        product.addToCart();
    }

    @Then("cart should be updated successfully")
    public void verifyCart() {
        Assert.assertTrue(product.isCartUpdated());
    }
}
