import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pageobject.MainPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ConstructorTest extends BaseTest {

    private MainPage mainPage;

    @BeforeEach
    public void setUp() {
        mainPage = new MainPage(driver);
        driver.get("https://qa-stellarburgers.education-services.ru");
    }

    @Test
    @DisplayName("Конструктор: Успешный переход к разделу 'Соусы' по клику на вкладку")
    public void navigateToSauces_ClickTab_TabBecomesActive() {
        mainPage.clickSaucesTab();
        assertTrue(mainPage.isTabSelected("Соусы"), "Вкладка 'Соусы' не активировалась");
    }

    @Test
    @DisplayName("Конструктор: Успешный переход к разделу 'Начинки' по клику на вкладку")
    public void navigateToFillings_ClickTab_TabBecomesActive() {
        mainPage.clickFillingsTab();
        assertTrue(mainPage.isTabSelected("Начинки"), "Вкладка 'Начинки' не активировалась");
    }

    @Test
    @DisplayName("Конструктор: Успешный переход к разделу 'Булки' после выбора другого раздела")
    public void navigateToBuns_ClickTab_TabBecomesActive() {
        mainPage.clickSaucesTab();
        mainPage.clickBunsTab();
        assertTrue(mainPage.isTabSelected("Булки"), "Вкладка 'Булки' не активировалась");
    }
}
