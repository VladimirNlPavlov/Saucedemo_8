package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {
    private final By title = By.cssSelector("[data-test='title']");
    private final String productsPageUrl = "inventory.html";
    private final By addBackpackBtn = By.cssSelector("[data-test='add-to-cart-sauce-labs-backpack']");
    private final By shoppingCart = By.cssSelector("[data-test='shopping-cart-badge']");


    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean pageTitleIsVisible() {
        return driver.findElement(title).isDisplayed();
    }

    public String getTitleText() {
        return driver.findElement(title).getText();
    }

    public boolean productsPageOpened() {
        return driver.getCurrentUrl().contains(productsPageUrl);
    }

    public void addToCart() {
        driver.findElement(addBackpackBtn).click();
    }

    public boolean cartBadgeIsVisible() {
        return driver.findElement(shoppingCart).isDisplayed();
    }

    public String getCartItemsText() {
        return driver.findElement(shoppingCart).getText();
    }
}
