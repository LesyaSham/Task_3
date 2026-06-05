import io.restassured.response.Response;
import model.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pageobject.MainPage;
import pageobject.LoginPage;
import pageobject.ProfilePage;
import steps.UserSteps;

import java.util.Random;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class NavigationTest extends BaseTest {

    private UserSteps userSteps;
    private MainPage mainPage;
    private LoginPage loginPage;
    private ProfilePage profilePage;

    private String email;
    private String password;
    private String name;
    private String userToken;

    @BeforeEach
    public void setUp() {
        userSteps = new UserSteps();
        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        profilePage = new ProfilePage(driver);

        email = "nav_user_" + new Random().nextInt(100000) + "@gmail.com";
        password = "password1234";
        name = "Olga";

        User user = new User(email, password, name);
        Response response = userSteps.createUser(user);
        userToken = response.path("accessToken");

        driver.get("https://qa-stellarburgers.education-services.ru");
        mainPage.clickProfileButton();
        loginPage.enterEmail(email);
        loginPage.enterPassword(password);
        loginPage.clickLoginButton();
    }

    @AfterEach
    public void tearDown() {
        if (userToken != null) {
            userSteps.deleteUser(userToken);
        }
    }

    @Test
    @DisplayName("Навигация: Переход в личный кабинет по клику на кнопку в шапке")
    public void navigateToProfile_ViaHeaderButton_ReturnsSuccess() {
        mainPage.clickProfileButton();
        assertTrue(profilePage.isProfileHintDisplayed(), "Переход в личный кабинет не выполнен");
    }

    @Test
    @DisplayName("Навигация: Переход из личного кабинета в конструктор по клику на 'Конструктор'")
    public void navigateToConstructor_ViaHeaderButton_ReturnsSuccess() {
        mainPage.clickProfileButton();
        mainPage.clickConstructorButton();
        assertTrue(mainPage.isConstructorHeaderDisplayed(), "Переход в конструктор по кнопке не выполнен");
    }

    @Test
    @DisplayName("Навигация: Переход из личного кабинета в конструктор по клику на логотип")
    public void navigateToConstructor_ViaLogoClick_ReturnsSuccess() {
        mainPage.clickProfileButton();
        mainPage.clickLogo();
        assertTrue(mainPage.isConstructorHeaderDisplayed(), "Переход в конструктор по логотипу не выполнен");
    }
}