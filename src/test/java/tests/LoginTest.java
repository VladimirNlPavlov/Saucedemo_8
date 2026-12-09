package tests;

import enums.LoginError;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static enums.TitleNaming.PRODUCTS;
import static org.junit.jupiter.api.Assertions.*;
import static user.UserFactory.*;

public class LoginTest extends BaseTest {

    @ParameterizedTest(name = "Проверка входа: {0} -> {1}")
    @EnumSource(LoginError.class)
    public void incorrectLogin(LoginError expectedError) {
        loginPage.open();
        loginPage.login(expectedError.getUser());
        assertTrue(loginPage.getMsgVisible());
        assertEquals(loginPage.getTitleText(), expectedError.getTextError());
    }

    @Test
    public void correctLogin() {
        loginPage.open();
        loginPage.login(withUserPermission());
        assertTrue(productsPage.productsPageOpened());
        assertTrue(productsPage.pageTitleIsVisible());
        assertEquals(productsPage.getTitleText(), PRODUCTS.getDisplayName());
        assertEquals(productsPage.getTitleColor(), "rgba(19, 35, 34, 1)");
    }

}
