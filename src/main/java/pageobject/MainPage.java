package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {
    private final WebDriver driver;

    private final By profileButton =
            By.xpath(".//p[text()='Личный Кабинет']/..");

    private final By loginAccountButton =
            By.xpath(".//button[text()='Войти в аккаунт']");

    private final By constructorButton =
            By.xpath(".//p[text()='Конструктор']/..");

    private final By logo =
            By.xpath(".//div[contains(@class, 'logo')]/a");

    private final By bunsTab =
            By.xpath(".//span[text()='Булки']/..");

    private final By saucesTab =
            By.xpath(".//span[text()='Соусы']/..");

    private final By fillingsTab =
            By.xpath(".//span[text()='Начинки']/..");

    private final By constructorHeader =
            By.xpath(".//h1[text()='Соберите бургер']");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Кликнуть по кнопке 'Личный кабинет' в шапке сайта")
    public void clickProfileButton() {
        driver.findElement(profileButton).click();
    }

    @Step("Кликнуть по кнопке 'Войти в аккаунт' на главной странице")
    public void clickLoginAccountButton() {
        driver.findElement(loginAccountButton).click();
    }

    @Step("Кликнуть по кнопке 'Конструктор' в шапке сайта")
    public void clickConstructorButton() {
        driver.findElement(constructorButton).click();
    }

    @Step("Кликнуть по логотипу 'Stellar Burgers'")
    public void clickLogo() {
        driver.findElement(logo).click();
    }

    @Step("Перейти в раздел 'Булки'")
    public void clickBunsTab() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
            .until(ExpectedConditions.elementToBeClickable(bunsTab));
        driver.findElement(bunsTab).click();
    }

    @Step("Перейти в раздел 'Соусы'")
    public void clickSaucesTab() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(saucesTab));
        driver.findElement(saucesTab).click();
    }

    @Step("Перейти в раздел 'Начинки'")
    public void clickFillingsTab() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(fillingsTab));
        driver.findElement(fillingsTab).click();
    }

    @Step("Проверить, выбран ли раздел в конструкторе: {tabName}")
    public boolean isTabSelected(String tabName) {
        By activeTabLocator = By.xpath(".//div[contains(@class, 'tab_type_current')]/span[text()='" + tabName + "']");
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.visibilityOfElementLocated(activeTabLocator));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Проверить, отображается ли заголовок конструктора 'Соберите бургер'")
    public boolean isConstructorHeaderDisplayed() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(constructorHeader));

        return driver.findElement(constructorHeader).isDisplayed();
    }
}
