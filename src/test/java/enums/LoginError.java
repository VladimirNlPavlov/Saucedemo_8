package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import user.User;
import user.UserFactory;

@AllArgsConstructor
@Getter
public enum LoginError {
    LOCKED_OUT(UserFactory.withLockedUserPermission(),
            "Epic sadface: Sorry, this user has been locked out."),
    EMPTY_USERNAME(UserFactory.withEmptyUsername(),
            "Epic sadface: Username is required"),
    EMPTY_PASSWORD(UserFactory.withEmptyPassword(),
            "Epic sadface: Password is required"),
    WRONG_PASSWORD(UserFactory.withWrongPassword(),
            "Epic sadface: Username and password do not match any user in this service");

    private final User user;
    private final String textError;
}
