package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.List;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;


public class SearchResultsPage {

    WebDriver driver;

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
    }

    By results = By.xpath("//div[@data-component-type='s-search-result']");
    By brandFilter = By.xpath("//span[text()='Samsung']");
    //By firstProduct = By.xpath("(//h2/a)[1]");

    public boolean areResultsDisplayed() {
        return driver.findElements(results).size() > 0;
    }

    public void applyBrandFilter() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(brandFilter)).click();
    }


    public void openFirstProduct() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // wait for search results to be present
        List<WebElement> products = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.xpath("//div[@data-component-type='s-search-result']//h2/a")
                )
        );

        // scroll to first product
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", products.get(0));

        // click first product
        products.get(0).click();
    }


}


