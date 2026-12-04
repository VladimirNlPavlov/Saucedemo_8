package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class CartPage extends BasePage {
    private final By cartButton = By.cssSelector(".shopping_cart_link");
    private final String cartPageUrl = "cart.html";
    private final By cartTitle = By.cssSelector("[data-test='title']");
    private final By listOfProducts = By.cssSelector(".inventory_item_name");
    public static final List<String> goodsList = List.of(
            "Sauce Labs Backpack",
            "Sauce Labs Bike Light",
            "Sauce Labs Bolt T-Shirt");


    public CartPage(WebDriver driver) {
        super(driver);
    }

    public ArrayList<String> getProductsNames() {

        List<WebElement> allProducts = driver.findElements(listOfProducts);

        ArrayList<String> names = new ArrayList<>();
        for (WebElement product : allProducts) {
            names.add(product.getText());
        }
        return names;
    }

    public void clickCartBtn() {
        driver.findElement(cartButton).click();
    }

    public boolean cartPageOpened() {
        return driver.getCurrentUrl().contains(cartPageUrl);
    }

    public boolean pageTitleIsVisible() {
        return driver.findElement(cartTitle).isDisplayed();
    }
}
