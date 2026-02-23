package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ForgotPage extends Base {
    private static final String URI_PAGE_PART = "/forgot-password";

    private final By restoreHeader = By.xpath("//h2[contains(text(),'Восстановление пароля')]");
    private final By linkToLoginPage = By.xpath(".//a[text()='Войти']");

    public ForgotPage(WebDriver driver) {
        super(driver);
    }

    @Step("Клик по кнопке 'Войти'")
    public void linkToLoginPageClick() {
        wait.until(ExpectedConditions.elementToBeClickable(linkToLoginPage)).click();
    }

    @Step("Проверка,открыта ли страница Восстановления пароля")
    public boolean isOpen() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(restoreHeader));
        return driver.getCurrentUrl().contains(URI_PAGE_PART);
    }

}
