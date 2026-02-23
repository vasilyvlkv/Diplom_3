package tests;

import general.Browser;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import pages.MainPage;
import static org.junit.Assert.assertTrue;

@Feature("Раздел Конструктор")
public class ConstructorTests {
    private final WebDriver driver = Browser.createDriverWMainPage();
    private final MainPage mainPage = new MainPage(driver);

    @After
    @Description("Удаление пользователя")
    public void tearDown() {
        driver.quit();
    }

    @Test
    @DisplayName("Проверка перехода на раздел `Булки`")
    @Description("Проверка, что секция `Булок` активна и в ней есть хотя бы несколько активных ингредиентов.")
    public void switchToBunsTab() {
        mainPage.clickOnBunsTab();
        mainPage.clickOnSaucesTab();
        mainPage.clickOnBunsTab();
        mainPage.checkToppingBun();
        assertTrue("Таб булочек не активен", mainPage.isBunsSectionActive());
        assertTrue("Раздел булочек не отображается", mainPage.isBunsSectionTitleDisplayed());
        assertTrue("Нету булочек", mainPage.getBunsCount() > 0);
    }

    @Test
    @DisplayName("Проверка перехода на раздел `Соусы`")
    @Description("Проверка, что секция `Соусы` активна и в ней есть хотя бы несколько активных ингредиентов.")
    public void switchToSaucesTab() {
        mainPage.clickOnBunsTab();
        mainPage.clickOnSaucesTab();
        mainPage.checkToppingSauce();
        assertTrue("Таб соусов не активен", mainPage.isSaucesSectionActive());
        assertTrue("Раздел соусов не отображается", mainPage.isSaucesSectionTitleDisplayed());
        assertTrue("Нет соусов", mainPage.getSaucesCount() > 0);
    }

    @Test
    @DisplayName("Проверка перехода на раздел `Начинки`")
    @Description("Проверка, что секция `Начинки` активна и в ней есть хотя бы несколько активных ингредиентов.")
    public void switchToFillingTab() {
        mainPage.clickOnBunsTab();
        mainPage.clickOnFillingsTab();
        mainPage.checkToppingFilling();
        assertTrue("Таб начинок не активен", mainPage.isFillingsSectionActive());
        assertTrue("Раздел начинок не отображается", mainPage.isFillingsSectionTitleDisplayed());
        assertTrue("Нет начинок", mainPage.getFillingsCount() > 0);
    }
}
