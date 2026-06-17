package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductsPage;

public class AddToCartTest extends BaseTest{
	 private ProductsPage productsPage;
	@BeforeMethod(alwaysRun = true)
    public void loginFirst() {
        new LoginPage(getDriver()).login("standard_user", "secret_sauce");
        productsPage = new ProductsPage(getDriver());
               
    }
	 // TC-ATC-001: Add single item
    // ---------------------------------------------------------------
    @Test(
        priority    = 1,
        groups      = {"smoke", "regression"},
        description = "Adding one product should show cart badge as 1"
    )
    public void tc_ATC_001_addSingleItem() {
       productsPage .addProductToCart("Sauce Labs Backpack");

        Assert.assertEquals(
            productsPage.getCartBadgeCount(), 1,
            "Cart badge should show 1 after adding one product"
        );
    }
 // TC-ATC-003: Remove item from Products page
    // ---------------------------------------------------------------
    @Test(
        priority    = 3,
        groups      = {"regression"},
        description = "Removing the only item should hide the cart badge"
    )
    public void tc_ATC_003_removeItem() {
        productsPage.addProductToCart("Sauce Labs Backpack");
        Assert.assertEquals(productsPage.getCartBadgeCount(), 1, "Precondition failed");

        productsPage.removeProductFromCart("Sauce Labs Backpack");

        Assert.assertFalse(
            productsPage.isCartBadgeVisible(),
            "Cart badge should disappear after removing the only item"
        );
    }

}
