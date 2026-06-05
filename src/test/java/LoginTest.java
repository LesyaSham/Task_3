import io.restassured.response.Response;
import model.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pageobject.*;
import steps.UserSteps;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest extends BaseTest {

    private UserSteps userSteps;
    private MainPage mainPage;
    private LoginPage loginPage;
    private RegisterPage registerPage;
    private ForgotPasswordPage forgotPasswordPage;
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
        registerPage = new RegisterPage(driver);
        forgotPasswordPage = new ForgotPasswordPage(driver);
        profilePage = new ProfilePage(driver);

        email = "login_user_" + new Random().nextInt(100000) + "@gmail.com";
        password = "password1234";
        name = "Olga";

        User user = new User(email, password, name);
        Response response = userSteps.createUser(user);
        userToken = response.path("accessToken");
    }

    @AfterEach
    public void tearDown() {
        if (userToken != null) {
            userSteps.deleteUser(userToken);
        }
    }

    @Test
    @DisplayName("Вход: Успешный вход по кнопке 'Войти в аккаунт' на главной странице")
    public void loginUser_ViaMainPageLoginButton_ReturnsSuccess() {
        driver.get("https://qa-stellarburgers.education-services.ru");

        mainPage.clickLoginAccountButton();
        loginPage.enterEmail(email);
        loginPage.enterPassword(password);
        loginPage.clickLoginButton();

        mainPage.clickProfileButton();
        assertTrue(profilePage.isProfileHintDisplayed(), "Вход через главную страницу не выполнен");
    }

    @Test
    @DisplayName("Вход: Успешный вход через кнопку 'Личный кабинет' в шапке")
    public void loginUser_ViaHeaderProfileButton_ReturnsSuccess() {
        driver.get("https://qa-stellarburgers.education-services.ru");

        mainPage.clickProfileButton();
        loginPage.enterEmail(email);
        loginPage.enterPassword(password);
        loginPage.clickLoginButton();

        mainPage.clickProfileButton();
        assertTrue(profilePage.isProfileHintDisplayed(), "Вход через Личный кабинет не выполнен");
    }

    @Test
    @DisplayName("Вход: Успешный вход через кнопку на форме регистрации")
    public void loginUser_ViaRegisterPageLink_ReturnsSuccess() {
        driver.get("https://qa-stellarburgers.education-services.ru");

        mainPage.clickProfileButton();
        loginPage.clickRegisterLink();
        registerPage.clickLoginLink();
        loginPage.enterEmail(email);
        loginPage.enterPassword(password);
        loginPage.clickLoginButton();

        mainPage.clickProfileButton();
        assertTrue(profilePage.isProfileHintDisplayed(), "Вход через страницу регистрации не выполнен");
    }

    @Test
    @DisplayName("Вход: Успешный вход через кнопку на форме восстановления пароля")
    public void loginUser_ViaForgotPasswordPageLink_ReturnsSuccess() {
        driver.get("https://qa-stellarburgers.education-services.ru");

        mainPage.clickProfileButton();
        loginPage.clickForgotPasswordLink();
        forgotPasswordPage.clickLoginLink();
        loginPage.enterEmail(email);
        loginPage.enterPassword(password);
        loginPage.clickLoginButton();

        mainPage.clickProfileButton();
        assertTrue(profilePage.isProfileHintDisplayed(), "Вход через страницу восстановления пароля не выполнен");
    }
}
