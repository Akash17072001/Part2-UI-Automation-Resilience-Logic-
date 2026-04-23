package PageObjects;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.*;
import java.util.stream.Collectors;

public class Inventorypage {

    WebDriver driver;
    WebDriverWait wait;

    By sortDropdown = By.className("product_sort_container");
    By prices = By.className("inventory_item_price");
    By addToCartBtns = By.xpath("//button[contains(text(),'Add to cart')]");
    By cartIcon = By.className("shopping_cart_link");

    public Inventorypage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void sortHighToLow() {
        Select select = new Select(
                wait.until(ExpectedConditions.visibilityOfElementLocated(sortDropdown))
        );
        select.selectByVisibleText("Price (high to low)");
    }

    public List<Double> getPrices() {
        List<WebElement> list = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(prices)
        );

        return list.stream()
                .map(e -> Double.parseDouble(e.getText().replace("$", "")))
                .collect(Collectors.toList());
    }

    public void addTopTwoItems() {
        List<WebElement> buttons = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(addToCartBtns)
        );

        buttons.get(0).click();
        buttons.get(1).click();
    }

    public void openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
    }
}