package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProductsTest extends BaseTest {

    @BeforeEach
    public void login() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
    }

    @Test
    public void addProductToCart() {
        productsPage.addToCart();
        assertTrue(productsPage.cartBadgeIsVisible());
        assertEquals(productsPage.getCartItemsText(), "1");
    }
}
