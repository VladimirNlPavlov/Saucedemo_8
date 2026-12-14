package tests;

import enums.LoginError;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static enums.TitleNaming.PRODUCTS;
import static org.junit.jupiter.api.Assertions.*;
import static user.UserFactory.*;

@Epic("Интернет-магазин Swag Labs")
@Feature("Авторизация")
@Owner("Vladimir Pavlov email@gmail.com")
public class LoginTest extends BaseTest {

    @TmsLink("Saucedemo_8")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Вход с некорректными данными")
    @ParameterizedTest(name = "Проверка входа: {0}")
    @DisplayName("Авторизация с некорректными логином или паролем")
    @EnumSource(LoginError.class)
    public void incorrectLogin(LoginError expectedError) {
        loginPage.open();
        loginPage.login(expectedError.getUser());
        assertTrue(loginPage.getMsgVisible());
        assertEquals(loginPage.getTitleText(), expectedError.getTextError());
    }

    @TmsLink("Saucedemo_8")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Вход с корректными данными")
    @Test
    @DisplayName("Авторизация с корректными логином и паролем")
    public void correctLogin() {
        loginPage.open();
        loginPage.login(withUserPermission());
        assertTrue(productsPage.productsPageOpened());
        assertTrue(productsPage.pageTitleIsVisible());
        assertEquals(productsPage.getTitleText(), PRODUCTS.getDisplayName());
        assertEquals(productsPage.getTitleColor(), "rgba(19, 35, 34, 1)");
    }
}
