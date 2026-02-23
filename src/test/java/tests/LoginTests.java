package tests;

import api.RegisterRequest;
import api.UserSteps;
import general.Browser;
import general.CredentialGenerator;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import pages.*;

@Feature("Вход")
public class LoginTests {
    private final WebDriver driver = Browser.createDriverWMainPage();
    private final MainPage mainPage = new MainPage(driver);
    private final LoginPage loginPage = new LoginPage(driver);
    private final RegisterPage registerPage = new RegisterPage(driver);
    private final ForgotPage forgotPasswordPage = new ForgotPage(driver);
    private final ProfilePage profilePage = new ProfilePage(driver);
    private String email;
    private String password;
    private String name;
    private String token;
    private final UserSteps steps = new UserSteps();

    @Before
    @Description("Регистрация пользователя")
    public void setUp() {
        email = CredentialGenerator.getEmail();
        password = CredentialGenerator.getString();
        name = CredentialGenerator.getString();
        token = steps.registerUser(new RegisterRequest(email, password, name)).checkRegister(email, name);
    }

    @After
    @Description("Удаление пользователя")
    public void tearDown() {
        driver.quit();
        if (token != null) {
            steps.deleteUser(token).checkDeleteUser();
        }
    }

    @Test
    @DisplayName("Вход в профиль через кнопку `Войти в аккаунт`")
    @Description("Переходим на страницу Авторизации через кнопку `Войти в аккаунт`")
    public void loginFromMainPage() {
        mainPage.enterToAccountButtonClick();
        loginPage.login(email, password);
        Assert.assertTrue(mainPage.isOpen());
        mainPage.linkToAccountClick();
        Assert.assertTrue(profilePage.isOpen());
    }

    @Test
    @DisplayName("Вход в профиль через Главную страницу")
    @Description("Переход на страницу Авторизации через кнопку `Личный кабинет` в заголовке страницы ")
    public void loginFromLoginPage() {
        mainPage.linkToAccountClick();
        loginPage.login(email, password);
        Assert.assertTrue(mainPage.isOpen());
        mainPage.linkToAccountClick();
        Assert.assertTrue(profilePage.isOpen());
    }

    @Test
    @DisplayName("Вход в профиль через форму Регистрации")
    @Description("Переход на страницу Авторизации, далее на страницу Регистрации")
    public void loginFromRegistrationPage() {
        mainPage.linkToAccountClick();
        Assert.assertTrue(loginPage.isOpen());
        loginPage.registrationLinkClick();
        Assert.assertTrue(registerPage.isOpen());
        registerPage.linkToLoginPageClick();
        loginPage.login(email, password);
        Assert.assertTrue(mainPage.isOpen());
        mainPage.linkToAccountClick();
        Assert.assertTrue(profilePage.isOpen());
    }

    @Test
    @DisplayName("Вход в профиль через форму Восстановления пароля")
    @Description("Переход на страницу Авторизации, далее на страницу Восстановления пароля")
    public void loginFromForgotPasswordPage() {
        mainPage.linkToAccountClick();
        Assert.assertTrue(loginPage.isOpen());
        loginPage.forgotPasswordLinkClick();
        Assert.assertTrue(forgotPasswordPage.isOpen());
        forgotPasswordPage.linkToLoginPageClick();
        loginPage.login(email, password);
        Assert.assertTrue(mainPage.isOpen());
        mainPage.linkToAccountClick();
        Assert.assertTrue(profilePage.isOpen());
    }}
