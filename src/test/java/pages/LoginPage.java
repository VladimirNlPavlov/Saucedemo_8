package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import user.User;

public class LoginPage extends BasePage {
    private final By loginInput = By.cssSelector("#user-name");
    private final By passwordInput = By.cssSelector("#password");
    private final By submitBtn = By.cssSelector("#login-button");
    private final By error = By.cssSelector("[role='alert']");
    private final By errorText = By.tagName("h3");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(BASE_URL);
    }

    public void login(User user) {
        driver.findElement(loginInput).sendKeys(user.getEmail());
        driver.findElement(passwordInput).sendKeys(user.getPassword());
        driver.findElement(submitBtn).click();
    }

    public boolean getMsgVisible() {
        return driver.findElement(error).isDisplayed();
    }

    public String getTitleText() {
        return driver.findElement(errorText).getText();
    }
}
