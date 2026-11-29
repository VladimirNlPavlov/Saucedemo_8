package tests;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductsTest extends BaseTest {

    @Test
    public void addProductToCart() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        productsPage.addToCart();
        assertEquals(productsPage.getCartItemsText(), "1");
    }
}
