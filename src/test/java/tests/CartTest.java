package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

public class CartTest extends BaseTest {

    List<String> goodsList = List.of(
            "Sauce Labs Backpack",
            "Sauce Labs Bike Light",
            "Sauce Labs Bolt T-Shirt");

    @BeforeEach
    public void loginAndAddProducts() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        for (String goods : goodsList) {
            productsPage.addProductToCart(goods);
        }
    }

    @Test
    public void getCartProducts() {
        cartPage.clickCartBtn();
        Assertions.assertTrue(cartPage.cartPageOpened());
        Assertions.assertTrue(cartPage.pageTitleIsVisible());
        Assertions.assertTrue(cartPage.getProductsNames().equals(goodsList));
    }
}
