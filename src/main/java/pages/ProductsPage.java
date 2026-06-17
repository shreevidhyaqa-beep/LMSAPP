package pages;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class ProductsPage {
	 private WebDriver driver;

	    // ── Locators ─────────────────────────────────────────────────────

	    @FindBy(className = "title")
	    private WebElement pageTitle;

	    @FindBy(className = "inventory_item")
	    private List<WebElement> allProductItems;

	    @FindBy(className = "inventory_item_name")
	    private List<WebElement> productNameElements;

	    @FindBy(className = "inventory_item_price")
	    private List<WebElement> productPriceElements;

	    @FindBy(css = ".shopping_cart_badge")
	    private WebElement cartBadge;

	    @FindBy(css = ".shopping_cart_link")
	    private WebElement cartLink;

	    @FindBy(css = ".product_sort_container")
	    private WebElement sortDropdown;

	    @FindBy(id = "react-burger-menu-btn")
	    private WebElement hamburgerMenu;

	    @FindBy(id = "logout_sidebar_link")
	    private WebElement logoutLink;

	    // ── Constructor ──────────────────────────────────────────────────

	    public ProductsPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    // ── Action Methods ───────────────────────────────────────────────

	    /**
	     * Adds a product to cart by its display name.
	     *
	     * SauceDemo button IDs follow the pattern:
	     *   "add-to-cart-sauce-labs-backpack"
	     * So we convert the product name to match.
	     */
	    public void addProductToCart(String productName) {
	        String buttonId = "add-to-cart-"
	            + productName.toLowerCase()
	                         .replace(" ", "-")
	                         .replace("(", "")
	                         .replace(")", "");
	        driver.findElement(By.id(buttonId)).click();
	    }

	    /**
	     * Removes a product from the cart (from the Products page).
	     */
	    public void removeProductFromCart(String productName) {
	        String buttonId = "remove-"
	            + productName.toLowerCase()
	                         .replace(" ", "-")
	                         .replace("(", "")
	                         .replace(")", "");
	        driver.findElement(By.id(buttonId)).click();
	    }

	    /**
	     * Adds every product visible on the page to the cart.
	     */
	    public void addAllProductsToCart() {
	        List<WebElement> addButtons =
	            driver.findElements(By.cssSelector("[data-test^='add-to-cart']"));
	        for (WebElement btn : addButtons) {
	            btn.click();
	        }
	    }

	    public void selectSortOption(String visibleText) {
	        new Select(sortDropdown).selectByVisibleText(visibleText);
	    }

	    public void goToCart() {
	        cartLink.click();
	    }

	    public void logout() {
	        hamburgerMenu.click();
	        logoutLink.click();
	    }

	    // ── Verification Methods ─────────────────────────────────────────

	    public boolean isProductsPageDisplayed() {
	        try {
	            return pageTitle.getText().equals("Products");
	        } catch (Exception e) {
	            return false;
	        }
	    }

	    public int getProductCount() {
	        return allProductItems.size();
	    }

	    public int getCartBadgeCount() {
	        try {
	            return Integer.parseInt(cartBadge.getText());
	        } catch (Exception e) {
	            return 0; // badge not visible = empty cart
	        }
	    }

	    public boolean isCartBadgeVisible() {
	        try {
	            return cartBadge.isDisplayed();
	        } catch (Exception e) {
	            return false;
	        }
	    }

	    public List<String> getProductNames() {
	        return productNameElements.stream()
	            .map(WebElement::getText)
	            .collect(Collectors.toList());
	    }

	    public List<Double> getProductPrices() {
	        return productPriceElements.stream()
	            .map(e -> Double.parseDouble(e.getText().replace("$", "")))
	            .collect(Collectors.toList());
	    }
	}
	

