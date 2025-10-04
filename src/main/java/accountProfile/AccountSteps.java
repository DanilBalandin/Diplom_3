package accountProfile;

import constans.Url;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import static constans.Endpoints.AccountEndpoint.*;
import static io.restassured.RestAssured.given;

public class AccountSteps extends Url {


    public AccountSteps() {

    }

    // Тут регаем нового пользователя
    @Step("Создание нового пользователя")
    @Description("Будем передавать данные для регистрации")
    public void createNewUser(Account userData) {
        setUrl();
        given()
                .header("Content-Type", "application/json")
                .body(userData)
                .post(REGISTER_ACCOUNT);
    }

    // Тут логинимся
    @Step("Аутентификация")
    @Description("Будем передавать данные для авторизации")
    public Response authenticate(Account userData) {
        setUrl();
        return given()
                .header("Content-type", "application/json")
                .body(userData)
                .when()
                .post(AUTHENTICATE_ACCOUNT);
    }

// Тут удаляем аккаунт
    @Step("Удаление аккаунта")
    @Description("Передаем токен и вызываем метод Delete")
    public void executeAccountRemoval(String accessToken) {
        setUrl();
        given()
                .header("Authorization", accessToken)
                .delete(REMOVE_ACCOUNT);
    }



}
