package tests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class LoginTest extends BaseTest {

    @ParameterizedTest(name = "Проверка входа: логин {0} и пароль {1}")
    @CsvSource({"locked_out_user, secret_sauce, 'Epic sadface: Sorry, this user has been locked out.'",
            "'', secret_sauce, 'Epic sadface: Username is required'",
            "standard_user, '', 'Epic sadface: Password is required'",
            "standard_user, secret, 'Epic sadface: Username and password do not match any user in this service'"})

    public void incorrectLogin(String username, String password, String expectedError) {
        loginPage.open();
        loginPage.login(username, password);
        assertTrue(loginPage.getMsgVisible());
        assertEquals(loginPage.getTitleText(), expectedError);
    }

    @Test
    public void correctLogin() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        assertTrue(productsPage.productsPageOpened());
        assertTrue(productsPage.pageTitleIsVisible());
        assertEquals(productsPage.getTitleText(), "Products");
        assertEquals(productsPage.getTitleColor(), "rgba(19, 35, 34, 1)");
    }
}
