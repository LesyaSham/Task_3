import io.restassured.response.Response;
import model.UserCredentials;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pageobject.LoginPage;
import pageobject.MainPage;
import pageobject.RegisterPage;
import steps.UserSteps;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegistrationTest extends BaseTest {

    private UserSteps userSteps;
    private RegisterPage registerPage;
    private LoginPage loginPage;
    private MainPage mainPage;

    private String email;
    private String password;
    private String name;
    private String userToken;

    @BeforeEach
    public void setUp() {
        userSteps = new UserSteps();
        registerPage = new RegisterPage(driver);
        loginPage = new LoginPage(driver);
        mainPage = new MainPage(driver);

        email = "ui_user_" + new Random().nextInt(100000) + "@gmail.com";
        password = "valid_password123";
        name = "Olga";
        userToken = null; // Изначально токена нет
    }

    @AfterEach
    public void tearDown() {
        if (userToken == null) {
            UserCredentials credentials = new UserCredentials(email, password);
            Response loginResponse = userSteps.loginUser(credentials);
            if (loginResponse.statusCode() == 200) {
                userToken = loginResponse.path("accessToken");
            }
        }
        if (userToken != null) {
            userSteps.deleteUser(userToken);
        }
    }

    @Test
    @DisplayName("Регистрация: Успешная регистрация пользователя при валидных данных")
    public void createUser_WithValidData_ReturnsSuccess() {
        driver.get("https://qa-stellarburgers.education-services.ru");
        mainPage.clickProfileButton();
        loginPage.clickRegisterLink();

        registerPage.enterName(name);
        registerPage.enterEmail(email);
        registerPage.enterPassword(password);
        registerPage.clickRegisterButton();

        assertTrue(loginPage.isLoginButtonDisplayed(),
                "После успешной регистрации переход на страницу входа не произошел");
    }

    @Test
    @DisplayName("Регистрация: Отображение ошибки некорректного пароля (меньше 6 символов)")
    public void createUser_WithShortPassword_ReturnsError() {
        driver.get("https://qa-stellarburgers.education-services.ru");
        mainPage.clickProfileButton();
        loginPage.clickRegisterLink();

        registerPage.enterName(name);
        registerPage.enterEmail(email);
        registerPage.enterPassword("12345");
        registerPage.clickRegisterButton();

        assertTrue(registerPage.isPasswordErrorDisplayed(),
                "Предупреждение о некорректном коротком пароле не отобразилось");
    }
}
