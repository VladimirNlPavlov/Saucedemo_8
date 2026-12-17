package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import user.User;
import user.UserFactory;

@AllArgsConstructor
@Getter
public enum LoginError {
    LOCKED_OUT("Saucedemo_8", UserFactory.withLockedUserPermission(),
            "Epic sadface: Sorry, this user has been locked out.",
            "заблокированный пользователь"),
    EMPTY_USERNAME("Saucedemo_9", UserFactory.withEmptyUsername(),
            "Epic sadface: Username is required",
            "пустой логин"),
    EMPTY_PASSWORD("Saucedemo_10", UserFactory.withEmptyPassword(),
            "Epic sadface: Password is required",
            "пустой пароль"),
    WRONG_PASSWORD("Saucedemo_11", UserFactory.withWrongPassword(),
            "Epic sadface: Username and password do not match any user in this service",
            "неверный пароль");

    private final String tmsLnk;
    private final User user;
    private final String textError;
    private final String description;
}
