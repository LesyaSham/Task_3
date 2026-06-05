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

public class LogoutTest extends BaseTest {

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

        email = "logout_user_" + new Random().nextInt(100000) + "@gmail.com";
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
    @DisplayName("Выход: Успешный выход из аккаунта по кнопке 'Выйти' в личном кабинете")
    public void logoutUser_ViaProfilePageButton_ReturnsSuccess() {
        mainPage.clickProfileButton();
        profilePage.clickLogoutButton();
        assertTrue(loginPage.isLoginButtonDisplayed(), "Выход из аккаунта не выполнен");
    }
}