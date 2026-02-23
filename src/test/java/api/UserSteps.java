package api;

import general.UserService;
import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;
import static org.apache.http.HttpStatus.SC_ACCEPTED;
import static org.apache.http.HttpStatus.SC_OK;
import static org.junit.Assert.assertTrue;

public class UserSteps {


    private final UserService api = new UserService();
    private ValidatableResponse response;

    private static final String ANSWER_ERROR_MESSAGE = "Ошибка в ответе сервера";

    @Step("Регистрация пользователя")
    public UserSteps registerUser(RegisterRequest user) {
        response = api.registerUser(user).then();
        return this;
    }

    @Step("Проверка успешной регистрации")
    public String checkRegister(String email, String name) {
        response.assertThat().statusCode(SC_OK);
        RegisterResponse registerResponse = response.extract().body().as(RegisterResponse.class);
        assertTrue(ANSWER_ERROR_MESSAGE,
                registerResponse.isSuccess() &&
                        (registerResponse.getUser() != null) &&
                        registerResponse.getUser().getEmail().equals(email) &&
                        registerResponse.getUser().getName().equals(name) &&
                        (registerResponse.getAccessToken() != null) &&
                        registerResponse.getAccessToken().startsWith("Bearer ") &&
                        (registerResponse.getRefreshToken() != null));

        return registerResponse.getAccessToken();
    }

    @Step("Авторизация пользователя")
    public UserSteps loginUser(LoginRequest user) {
        response = api.loginUser(user).then();
        return this;
    }

    @Step("Проверка успешной авторизации")
    public String checkLoginUser(String email, String name) {
        response.assertThat().statusCode(SC_OK);
        RegisterResponse loginResponse = response.extract().body().as(RegisterResponse.class);
        assertTrue(ANSWER_ERROR_MESSAGE,
                loginResponse.isSuccess() &&
                        (loginResponse.getUser() != null) &&
                        loginResponse.getUser().getEmail().equals(email) &&
                        loginResponse.getUser().getName().equals(name) &&
                        (loginResponse.getAccessToken() != null) &&
                        loginResponse.getAccessToken().startsWith("Bearer ") &&
                        (loginResponse.getRefreshToken() != null));
        return loginResponse.getAccessToken();
    }

    @Step("Удаление пользователя")
    public UserSteps deleteUser(String token) {
        response = api.deleteUser(token).then();
        return this;
    }

    @Step("Проверка успешного удаления")
    public void checkDeleteUser() {
        response.assertThat().statusCode(SC_ACCEPTED);
    }
}
