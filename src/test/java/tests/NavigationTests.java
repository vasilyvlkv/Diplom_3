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

@Feature("Переходы")
public class NavigationTests {
    private final WebDriver driver = Browser.createDriverWMainPage();
    private final MainPage mainPage = new MainPage(driver);
    private final LoginPage loginPage = new LoginPage(driver);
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
    @DisplayName("Переход в личный кабинет")
    @Description("Проверка перехода по клику на «Личный кабинет»")
    public void loginFromMainPage() {
        mainPage.enterToAccountButtonClick();
        loginPage.login(email, password);
        Assert.assertTrue(mainPage.isOpen());
        mainPage.linkToAccountClick();
        Assert.assertTrue(profilePage.isOpen());
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор")
    @Description("Проверка перехода из личного кабинета по клику на «Конструктор»")
    public void getConstructor() {
        mainPage.enterToAccountButtonClick();
        loginPage.login(email, password);
        Assert.assertTrue(mainPage.isOpen());
        mainPage.linkToAccountClick();
        Assert.assertTrue(profilePage.isOpen());
        profilePage.linkToConstructorClick();
        Assert.assertTrue(mainPage.isOpen());
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор")
    @Description("Проверка перехода из личного кабинета по клику на логотип Stellar Burgers")
    public void getStellar() {
        mainPage.enterToAccountButtonClick();
        loginPage.login(email, password);
        Assert.assertTrue(mainPage.isOpen());
        mainPage.linkToAccountClick();
        Assert.assertTrue(profilePage.isOpen());
        profilePage.linkToLogoClick();
        Assert.assertTrue(mainPage.isOpen());
    }

    @Test
    @DisplayName("Выход из аккаунта")
    @Description("Проверка выхода по кнопке «Выйти» в личном кабинете")
    public void getExit() {
        mainPage.enterToAccountButtonClick();
        loginPage.login(email, password);
        Assert.assertTrue(mainPage.isOpen());
        mainPage.linkToAccountClick();
        Assert.assertTrue(profilePage.isOpen());
        profilePage.exitButtonClick();
        Assert.assertTrue(loginPage.isOpen());
    }
}
