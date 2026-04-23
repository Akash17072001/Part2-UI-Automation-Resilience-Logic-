package Testcase;

import Base.Baseclass;
import PageObjects.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.*;

public class TC_Login_AddToCart extends Baseclass{

    @Test
    public void verifyEndToEndFlow() {

        Loginpage login = new Loginpage(driver);
        Inventorypage home = new Inventorypage(driver);
        Cartpage cart = new Cartpage(driver);
        CheckoutPage checkout = new CheckoutPage(driver);

        // Login
        login.login("standard_user", "secret_sauce");

        // Sort products
        home.sortHighToLow();

        // Assertion: verify sorting (first is highest)
        List<Double> prices = home.getPrices();
        double first = prices.get(0);
        double max = Collections.max(prices);

        Assert.assertEquals(first, max, "First item is not the most expensive");

        // Add top 2 items
        home.addTopTwoItems();

        // Checkout flow
        home.openCart();
        cart.clickCheckout();

        checkout.enterDetails("John", "Doe", "411001");
        checkout.finishOrder();

        // Final assertion
        Assert.assertEquals(
                checkout.getSuccessMessage(),
                "Thank you for your order!",
                "Order confirmation failed"
        );
    }
}