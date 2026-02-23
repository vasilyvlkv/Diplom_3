package tests;

import api.LoginRequest;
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
import pages.LoginPage;
import pages.MainPage;
import pages.RegisterPage;

@Feature("Регистрация")
public class RegisterTests {
    private final WebDriver driver = Browser.createDriverWMainPage();
    private final MainPage mainPage = new MainPage(driver);
    private final LoginPage loginPage = new LoginPage(driver);
    private final RegisterPage registerPage = new RegisterPage(driver);

    private String email;
    private String password;
    private String name;
    private String token;
    private final UserSteps steps = new UserSteps();


    @Before
    @Description("Инициализация учетных данных")
    public void setUp() {
        email = CredentialGenerator.getEmail();
        password = CredentialGenerator.getString();
        name = CredentialGenerator.getString();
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
    @DisplayName("Успешная регистрация")
    @Description("Регистрация пользователя через UI, проверка через API")
    public void registrationTest() {
        mainPage.linkToAccountClick();
        Assert.assertTrue(loginPage.isOpen());
        loginPage.registrationLinkClick();
        Assert.assertTrue(registerPage.isOpen());
        registerPage.nameFieldInput(name);
        registerPage.emailFieldInput(email);
        registerPage.passwordFieldInput(password);
        registerPage.registerButtonClick();
        Assert.assertTrue(loginPage.isOpen());
        token = steps.loginUser(new LoginRequest(email, password)).checkLoginUser(email, name);
    }

    @Test
    @DisplayName("Неуспешная регистрация")
    @Description("Регистрация пользователя с коротким паролем")
    public void registrationFailTest() {
        mainPage.linkToAccountClick();
        Assert.assertTrue(loginPage.isOpen());
        loginPage.registrationLinkClick();
        Assert.assertTrue(registerPage.isOpen());
        registerPage.nameFieldInput(name);
        registerPage.emailFieldInput(email);
        registerPage.passwordFieldInput(password.substring(12));
        System.out.println(password.substring(12));
        registerPage.registerButtonClick();
        registerPage.passwordErrorVisibilityCheck();
        registerPage.passwordErrorGetMessageText();
    }

}
