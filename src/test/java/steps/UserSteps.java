package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.User;
import model.UserCredentials;
import static io.restassured.RestAssured.given;

public class UserSteps {

    @Step("Отправить POST-запрос на создание пользователя /api/auth/register")
    public Response createUser(User user) {
        return given()
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .post("/api/auth/register");
    }

    @Step("Отправить POST-запрос на авторизацию /api/auth/login")
    public Response loginUser(UserCredentials userCredentials) {
        return given()
                .contentType(ContentType.JSON)
                .body(userCredentials)
                .when()
                .post("/api/auth/login");
    }

    @Step("Отправить DELETE-запрос на удаление пользователя с token")
    public Response deleteUser(String token) {
        return given()
                .header("Authorization", token)
                .when()
                .delete("/api/auth/user");
    }
}
