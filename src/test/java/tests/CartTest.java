package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pages.CartPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CartTest extends BaseTest {

    @BeforeEach
    public void loginAndAddProducts() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        for (String goods : CartPage.goodsList) {
            productsPage.addProductToCart(goods);
        }
    }

    @Test
    public void getCartProducts() throws InterruptedException {
        cartPage.clickCartBtn();
        assertTrue(cartPage.cartPageOpened());
        assertTrue(cartPage.pageTitleIsVisible());
        assertEquals(cartPage.getProductsNames(), CartPage.goodsList);
    }
}
