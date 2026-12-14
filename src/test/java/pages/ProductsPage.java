package pages;

import io.qameta.allure.Step;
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

    @Step("Проверить, что открыта страница товаров")
    public boolean productsPageOpened() {
        return driver.getCurrentUrl().contains(productsPageUrl);
    }

    @Step("Проверить, что заголовок страницы товаров отображается")
    public boolean pageTitleIsVisible() {
        return driver.findElement(productTitle).isDisplayed();
    }

    @Step("Получить цвет заголовка страницы товаров")
    public String getTitleColor() {
        return driver.findElement(productTitle).getCssValue("color");
    }

    @Step("Получить текст заголовка страницы товаров")
    public String getTitleText() {
        return driver.findElement(productTitle).getText();
    }

    @Step("Добавить товар в корзину")
    public void addProductToCart(String goodsName) {
        By addToCartBtn = By.xpath(ADD_TO_CART.formatted(goodsName));
        driver.findElement(addToCartBtn).click();
    }

    @Step("Проверить, что счётчик корзины отображается")
    public boolean cartBadgeIsVisible() {
        return driver.findElement(shoppingCart).isDisplayed();
    }

    @Step("Получить цвет фона счётчика корзины")
    public String cartBadgeColor() {
        return driver.findElement(shoppingCart).getCssValue("background-color");
    }

    @Step("Получить количество товаров из счётчика корзины")
    public int getCartItemsText() {
        return Integer.parseInt(driver.findElement(shoppingCart).getText());
    }
}
