package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class RegisterPage extends Base {
    private static final String URI_PAGE_PART = "/register";

    private boolean isPasswordErrorEnabled;
    private String passwordErrorMessage;

    private final By registerHeader = By.xpath("//h2[contains(text(),'Регистрация')]");
    private final By nameField = By.xpath(".//label[text()='Имя']/parent::div/input");
    private final By emailField = By.xpath(".//label[text()='Email']/parent::div/input");
    private final By passwordField = By.xpath(".//label[text()='Пароль']/parent::div/input");
    private final By registerButton = By.xpath(".//button[text()='Зарегистрироваться']");
    private final By passwordError = By.xpath("//div[@class='input__container' and .//input[@name='Пароль']]//p[contains(@class, 'input__error')]");
    private final By linkToLoginPage = By.cssSelector("a[href='/login']");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    @Step("Заполнение поля 'Имя'")
    public void nameFieldInput(String name) {
        wait.until(ExpectedConditions.elementToBeClickable(nameField)).sendKeys(name);
    }

    @Step("Заполнение поля 'Email'")
    public void emailFieldInput(String email) {
        wait.until(ExpectedConditions.elementToBeClickable(emailField)).sendKeys(email);
    }

    @Step("Заполнение поля 'Пароль'")
    public void passwordFieldInput(String password) {
        wait.until(ExpectedConditions.elementToBeClickable(passwordField)).sendKeys(password);
    }

    @Step("Клик по кнопке 'Зарегистрироваться'")
    public void registerButtonClick() {
        wait.until(ExpectedConditions.elementToBeClickable(registerButton)).click();
    }

    @Step("Клик по гиперссылке 'Войти'")
    public void linkToLoginPageClick() {
        wait.until(ExpectedConditions.elementToBeClickable(linkToLoginPage)).click();
    }

    @Step("Проверка, открыта ли страница Регистрации")
    public boolean isOpen() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(registerHeader));
        return driver.getCurrentUrl().contains(URI_PAGE_PART);
    }

    @Step("Проверка наличия ошибки под полем 'Пароль'")
    public boolean passwordErrorVisibilityCheck() {
        isPasswordErrorEnabled = wait.until(ExpectedConditions.elementToBeClickable(passwordError)).isEnabled();
        return isPasswordErrorEnabled;
    }

    @Step("Получение текста ошибки под полем 'Пароль'")
    public String passwordErrorGetMessageText() {
        passwordErrorMessage = wait.until(ExpectedConditions.elementToBeClickable(passwordError)).getText();
        return passwordErrorMessage;
    }
}
