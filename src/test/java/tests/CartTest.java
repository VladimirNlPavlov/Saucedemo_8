package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static enums.TitleNaming.CARTS;
import static user.UserFactory.withUserPermission;

@Epic("Интернет-магазин Swag Labs")
@Feature("Страница корзины")
@Owner("Vladimir Pavlov email@gmail.com")
public class CartTest extends BaseTest {

    List<String> goodsList = List.of(
            "Sauce Labs Backpack",
            "Sauce Labs Bike Light",
            "Sauce Labs Bolt T-Shirt");

    @BeforeEach
    public void loginAndAddProducts() {
        loginPage.open();
        loginPage.login(withUserPermission());

        for (String goods : goodsList) {
            productsPage.addProductToCart(goods);
        }
    }

    @TmsLink("Saucedemo_8")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Отображение товаров в корзине")
    @Test
    @DisplayName("Проверка товаров в корзине")
    public void getCartProducts() {
        cartPage.clickCartBtn();
        softly.assertThat(cartPage.cartPageOpened()).isTrue();
        softly.assertThat(cartPage.pageTitleIsVisible()).isTrue();
        softly.assertThat(cartPage.getTitleText()).isEqualTo(CARTS.getDisplayName());
        softly.assertThat(cartPage.getProductsNames()).isEqualTo(goodsList);
    }
}
