package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {
    private final String ADD_TO_CART =
            "//*[text()='%s']//ancestor::div[@class='inventory_item']//child::button[text()='Add to cart']";
    private final By productTitle = By.cssSelector("[data-test='title']");
    private final String productsPageUrl = "inventory.html";
    private final By shoppingCart = By.cssSelector("[data-test='shopping-cart-badge']");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean pageTitleIsVisible() {
        return driver.findElement(productTitle).isDisplayed();
    }

    public String getTitleColor() {
        return driver.findElement(productTitle).getCssValue("color");
    }

    public String getTitleText() {
        return driver.findElement(productTitle).getText();
    }

    public boolean productsPageOpened() {
        return driver.getCurrentUrl().contains(productsPageUrl);
    }


    public void addProductToCart(String goodsName) {
        By addToCartBtn = By.xpath(ADD_TO_CART.formatted(goodsName));
        driver.findElement(addToCartBtn).click();
    }

    public boolean cartBadgeIsVisible() {
        return driver.findElement(shoppingCart).isDisplayed();
    }

    public String cartBadgeColor() {
        return driver.findElement(shoppingCart).getCssValue("background-color");
    }

    public int getCartItemsText() {
        return Integer.parseInt(driver.findElement(shoppingCart).getText());
    }
}
