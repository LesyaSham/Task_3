package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {
    private final WebDriver driver;

    private final By nameField =
            By.xpath(".//label[text()='Имя']/../input");

    private final By emailField =
            By.xpath(".//label[text()='Email']/../input");

    private final By passwordField =
            By.xpath(".//label[text()='Пароль']/../input");

    private final By registerButton =
            By.xpath(".//button[text()='Зарегистрироваться']");

    private final By loginLink =
            By.xpath(".//a[text()='Войти']");

    private final By passwordError =
            By.xpath(".//p[text()='Некорректный пароль']");


    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Ввести имя в форму регистрации: {name}")
    public void enterName(String name) {
        new WebDriverWait(driver, Duration.ofSeconds(5))
            .until(ExpectedConditions.visibilityOfElementLocated(nameField));

        driver.findElement(nameField).sendKeys(name);
    }

    @Step("Ввести email в форму регистрации: {email}")
    public void enterEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    @Step("Ввести пароль в форму регистрации: {password}")
    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    @Step("Кликнуть по кнопке 'Зарегистрироваться'")
    public void clickRegisterButton() {
        driver.findElement(registerButton).click();
    }

    @Step("Кликнуть по ссылке 'Войти' на странице регистрации")
    public void clickLoginLink() {
        driver.findElement(loginLink).click();
    }

    @Step("Проверить, отображается ли ошибка 'Некорректный пароль'")
    public boolean isPasswordErrorDisplayed() {
        return driver.findElement(passwordError).isDisplayed();
    }
}
