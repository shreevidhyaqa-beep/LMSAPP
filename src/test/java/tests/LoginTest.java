package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import dataProviders.LoginDataProvider;
import pages.LoginPage;
import pages.ProductsPage;

public class LoginTest extends BaseTest {
	@Test
	public void tc_LT_001_validLogin() {
		LoginPage loginPage = new LoginPage(getDriver());
		// ProductsPage productsPage = new ProductsPage(getDriver());

		loginPage.login("standard_user", "secret_sauce");

		Assert.assertTrue(getDriver().getCurrentUrl().contains("inventory"), "Login Failed"

		);
		

	}

	@Test(priority = 2, groups = { "regression" }, description = "Locked out user should see a lock-out error message")
	public void tc_LT_002_lockedOutUser() {
		LoginPage loginPage = new LoginPage(getDriver());

		loginPage.login("locked_out_user", "secret_sauce");

		Assert.assertTrue(loginPage.isErrorDisplayed(), "Error message should appear for locked out user");
		Assert.assertTrue(loginPage.getErrorMessage().contains("Sorry, this user has been locked out."),
				"Wrong error message. Actual: " + loginPage.getErrorMessage());
	}

	@Test(priority = 6, groups = { "smoke",
			"regression" }, description = "Data-driven: valid login for multiple user types from Excel", dataProvider = "validLoginData", dataProviderClass = LoginDataProvider.class)
	public void tc_LT_006_dataDriverValidLogin(String username, String password) {
		LoginPage loginPage = new LoginPage(getDriver());
		ProductsPage productsPage = new ProductsPage(getDriver());

		loginPage.login(username, password);

		Assert.assertTrue(productsPage.isProductsPageDisplayed(), "Products page should appear for user: " + username);
	}
	@Test(
		    priority          = 7,
		    groups            = {"regression"},
		    description       = "Data-driven: invalid login scenarios from Excel",
		    dataProvider      = "invalidLoginData",
		    dataProviderClass = LoginDataProvider.class
		)
	public void tc_LT_007_dataDriverInvalidLogin(String username, String password, String expectedError) {
		LoginPage loginPage = new LoginPage(getDriver());

		loginPage.login(username, password);

		Assert.assertTrue(loginPage.isErrorDisplayed(), "Error should be shown for username='" + username + "'");
		Assert.assertTrue(loginPage.getErrorMessage().contains(expectedError),
				"Expected error: '" + expectedError + "' | Actual: " + loginPage.getErrorMessage());
	}

}
