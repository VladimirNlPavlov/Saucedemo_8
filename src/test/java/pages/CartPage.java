package pages;

import io.qameta.allure.Step;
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

    @Step("Получить названия товаров в корзине")
    public ArrayList<String> getProductsNames() {

        List<WebElement> allProducts = driver.findElements(listOfProducts);

        ArrayList<String> names = new ArrayList<>();
        for (WebElement product : allProducts) {
            names.add(product.getText());
        }
        return names;
    }

    @Step("Открыть страницу корзины")
    public void clickCartBtn() {
        driver.findElement(cartButton).click();
    }

    @Step("Проверить, что открыта страница корзины")
    public boolean cartPageOpened() {
        return driver.getCurrentUrl().contains(cartPageUrl);
    }

    @Step("Проверить, что заголовок страницы отображается")
    public boolean pageTitleIsVisible() {
        wait.until((ExpectedConditions.visibilityOfElementLocated(cartTitle)));
        return driver.findElement(cartTitle).isDisplayed();
    }

    @Step("Получить названия товаров в корзине")
    public String getTitleText() {
        wait.until((ExpectedConditions.visibilityOfElementLocated(cartTitle)));
        return driver.findElement(cartTitle).getText();
    }
}
