package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProfilePage extends Base {
    private static final String URI_PAGE_PART = "/profile";

    private final By profileHeader = By.xpath("//a[text()='Профиль']");
    private final By linkToConstructor = By.xpath("//p[.='Конструктор']");
    private final By headLogo = By.xpath("//div[contains(@class, 'AppHeader_header__logo')]");
    private final By exitButton = By.xpath("//button[.='Выход']");

    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    @Step("Проверка, открыта ли страница Профиля")
    public boolean isOpen() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(profileHeader));
        return driver.getCurrentUrl().contains(URI_PAGE_PART);
    }

    @Step("Переход на страницу Конструктор")
    public void linkToConstructorClick() {
        wait.until(ExpectedConditions.elementToBeClickable(linkToConstructor)).click();
    }

    @Step("Переход по клику на логотип")
    public void linkToLogoClick() {
        wait.until(ExpectedConditions.elementToBeClickable(headLogo)).click();
    }

    @Step("Клик по кнопке 'Выход'")
    public void exitButtonClick() {
        wait.until(ExpectedConditions.elementToBeClickable(exitButton)).click();
    }
}
