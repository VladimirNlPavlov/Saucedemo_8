package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

public class CartPage extends BasePage {
    private final By cartButton = By.cssSelector(".shopping_cart_link");
    private final String cartPageUrl = "cart.html";
    private final By cartTitle = By.cssSelector("[data-test='title']");
    private final By listOfProducts = By.cssSelector(".inventory_item_name");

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
        wait.until((ExpectedConditions.visibilityOfElementLocated(cartTitle)));
        return driver.findElement(cartTitle).isDisplayed();
    }

    public String getTitleText() {
        wait.until((ExpectedConditions.visibilityOfElementLocated(cartTitle)));
        return driver.findElement(cartTitle).getText();
    }
}
