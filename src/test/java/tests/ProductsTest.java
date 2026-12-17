package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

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

    @Severity(SeverityLevel.BLOCKER)
    @Story("Добавление товаров в корзину")
    @ParameterizedTest(name = "Добавление {0} товаров в корзину")
    @ValueSource(ints = {1, 3, 5})
    @DisplayName("Счётчик корзины показывает количество добавленных товаров")
    public void cartBadgeShowsAddedCount(int count) {
        addProductsToCart(count);
        softly.assertThat(productsPage.cartBadgeIsVisible()).isTrue();
        softly.assertThat("rgba(226, 35, 26, 1)").isEqualTo(productsPage.cartBadgeColor());
        softly.assertThat(count).isEqualTo(productsPage.getCartItemsText());
    }
}
