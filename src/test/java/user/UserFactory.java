package user;

import utils.PropertyReader;

public class UserFactory {

    public static User withUserPermission() {
        return new User(
                PropertyReader.getProperty("saucedemo.user"),
                PropertyReader.getProperty("saucedemo.password")
        );
    }

    public static User withLockedUserPermission() {
        return new User(
                PropertyReader.getProperty("saucedemo.locked"),
                PropertyReader.getProperty("saucedemo.password")
        );
    }

    public static User withEmptyUsername() {
        return new User(
                PropertyReader.getProperty("saucedemo.emptyUser"),
                PropertyReader.getProperty("saucedemo.password")
        );
    }

    public static User withEmptyPassword() {
        return new User(
                PropertyReader.getProperty("saucedemo.user"),
                PropertyReader.getProperty("saucedemo.emptyPassword")
        );
    }

    public static User withWrongPassword() {
        return new User(
                PropertyReader.getProperty("saucedemo.user"),
                PropertyReader.getProperty("saucedemo.wrongPassword")
        );
    }
}
