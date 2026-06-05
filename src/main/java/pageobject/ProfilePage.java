package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProfilePage {
    private final WebDriver driver;

    private final By logoutButton = By.xpath(".//button[text()='Выход']");
    private final By profileHint = By.xpath(".//p[contains(text(), 'В этом разделе вы можете изменить свои персональные данные')]");

    public ProfilePage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Кликнуть по кнопке 'Выход' в личном кабинете")
    public void clickLogoutButton() {
        driver.findElement(logoutButton).click();
    }

    @Step("Проверить, отображается ли подсказка профиля (подтверждение входа)")
    public boolean isProfileHintDisplayed() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(profileHint));

        return driver.findElement(profileHint).isDisplayed();
    }
}
