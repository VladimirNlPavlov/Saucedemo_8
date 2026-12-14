package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static user.UserFactory.withUserPermission;

@Epic("Интернет-магазин Swag Labs")
@Feature("Страница товаров")
@Owner("Vladimir Pavlov email@gmail.com")
public class ProductsTest extends BaseTest {
    List<String> goodsList =
            List.of("Sauce Labs Backpack", "Sauce Labs Bike Light",
                    "Sauce Labs Bolt T-Shirt", "Sauce Labs Fleece Jacket",
                    "Sauce Labs Onesie", "Test.allTheThings() T-Shirt (Red)");

    public void addProductsToCart(int count) {
        for (int i = 0; i < count; i++) {
            productsPage.addProductToCart(goodsList.get(i));
        }
    }

    @BeforeEach
    public void login() {
        loginPage.open();
        loginPage.login(withUserPermission());
    }

    @TmsLink("Saucedemo_8")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Добавление товаров в корзину")
    @Test
    @DisplayName("Добавление 1 товара в корзину")
    public void addOneProductToCart() {
        productsPage.addProductToCart("Sauce Labs Backpack");
        assertTrue(productsPage.cartBadgeIsVisible());
        assertEquals("rgba(226, 35, 26, 1)", productsPage.cartBadgeColor());
        assertEquals(1, productsPage.getCartItemsText());
    }

    @TmsLink("Saucedemo_8")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Добавление товаров в корзину")
    @Test
    @DisplayName("Добавление 3 товаров в корзину")
    public void addThreeProductsToCart() {
        addProductsToCart(3);
        assertEquals(3, productsPage.getCartItemsText());
    }

    @TmsLink("Saucedemo_8")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Добавление товаров в корзину")
    @Test
    @DisplayName("Добавление 5 товаров в корзину")
    public void addFiveProductsToCart() {
        addProductsToCart(5);
        assertEquals(5, productsPage.getCartItemsText());
    }
}
