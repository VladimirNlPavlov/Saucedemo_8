package tests;

import enums.LoginError;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static enums.TitleNaming.PRODUCTS;
import static user.UserFactory.*;

@Epic("Интернет-магазин Swag Labs")
@Feature("Авторизация")
@Owner("Vladimir Pavlov email@gmail.com")
public class LoginTest extends BaseTest {

    @Severity(SeverityLevel.CRITICAL)
    @Story("Вход с некорректными данными")
    @ParameterizedTest(name = "Проверка входа: {0}")
    @DisplayName("Авторизация с некорректными логином или паролем")
    @EnumSource(LoginError.class)
    public void incorrectLogin(LoginError expectedError) {
        Allure.tms(expectedError.getTmsLnk(), expectedError.getDescription());
        loginPage.open();
        loginPage.login(expectedError.getUser());
        softly.assertThat(loginPage.getMsgVisible()).isTrue();
        softly.assertThat(loginPage.getTitleText()).isEqualTo(expectedError.getTextError());
    }

    @TmsLink("Saucedemo_8")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Вход с корректными данными")
    @Test
    @DisplayName("Авторизация с корректными логином и паролем")
    public void correctLogin() {
        loginPage.open();
        loginPage.login(withUserPermission());
        softly.assertThat(productsPage.productsPageOpened()).isTrue();
        softly.assertThat(productsPage.pageTitleIsVisible()).isTrue();
        softly.assertThat(productsPage.getTitleText()).isEqualTo(PRODUCTS.getDisplayName());
        softly.assertThat(productsPage.getTitleColor()).isEqualTo("rgba(19, 35, 34, 1)");
    }
}
