package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends Base {
    private static final String URI_PAGE_PART = "/login";

    private final By loginHeader = By.xpath("//h2[contains(text(),'Вход')]");
    private final By emailField = By.xpath(".//label[text()='Email']/parent::div/input");
    private final By passwordField = By.xpath(".//label[text()='Пароль']/parent::div/input");
    private final By loginButton = By.xpath(".//button[text()='Войти']");
    private final By registerLink = By.cssSelector("a[href='/register']");
    private final By forgotPasswordLink = By.cssSelector("a[href='/forgot-password']");


    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Авторизация по email и password")
    public void login(String email, String password) {
        isOpen();
        emailFieldInput(email);
        passwordFieldInput(password);
        loginButtonClick();
    }

    @Step("Заполнение поля 'Email'")
    public void emailFieldInput(String email) {
        wait.until(ExpectedConditions.elementToBeClickable(emailField)).sendKeys(email);
    }

    @Step("Заполнение поля 'Пароль'")
    public void passwordFieldInput(String password) {
        wait.until(ExpectedConditions.elementToBeClickable(passwordField)).sendKeys(password);
    }

    @Step("Клик по кнопке 'Войти'")
    public void loginButtonClick() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    @Step("Клик по ссылке перехода на страницу Регистрации со страницы Логина")
    public void registrationLinkClick() {
        wait.until(ExpectedConditions.elementToBeClickable(registerLink)).click();
    }

    @Step("Клик на ссылку перехода на страницу Восстановления пароля со страницы Логина")
    public void forgotPasswordLinkClick() {
        wait.until(ExpectedConditions.elementToBeClickable(forgotPasswordLink)).click();
    }

    @Step("Проверка, открыта ли страница Логина")
    public boolean isOpen() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginHeader));
        return driver.getCurrentUrl().contains(URI_PAGE_PART);
    }
}
