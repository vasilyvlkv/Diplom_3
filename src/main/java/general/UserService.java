package general;

import api.LoginRequest;
import io.qameta.allure.Step;
import api.BaseService;
import api.RegisterRequest;
import io.restassured.response.Response;

public class UserService extends BaseService {
    private static final String registerPath = "/api/auth/register";
    private static final String loginPath = "/api/auth/login";
    private static final String userPath = "/api/auth/user";

    @Step("Создание пользователя")
    public Response registerUser(RegisterRequest user) {
        return doPostRequest(registerPath, user);
    }

    @Step("Авторизация пользователя")
    public Response loginUser(LoginRequest login) {
        return doPostRequest(loginPath, login);
    }
    @Step("Удаление пользователя")
    public Response deleteUser(String token) {
        return doDeleteRequest(userPath, token);
    }
}
