package pages;

import dev.failsafe.internal.util.Assert;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class MainPage extends Base {

    private final By mainHeader = By.xpath("//h1[contains(text(),'Соберите бургер')]");
    private final By linkToAccountPage = By.cssSelector("a[href='/account']");
    private final By enterToAccountButton = By.xpath(".//button[text()='Войти в аккаунт']");
    private final By activeTab = By.xpath("//div[contains(@class, 'tab_tab_type_current__2BEPc')]");
    private final By tabHeader = (By.xpath("//h2[@class='text text_type_main-medium mb-6 mt-10']"));
    private final By tabContainer = (By.xpath("//div[contains(@style, 'display: flex')]"));
    private final String sectionTitleFormatString = "//h2[text()='%s']";
    private final By ingredientsList = By.className("BurgerIngredients_ingredients__list__2A-mT");
    private final By ingredientItem = By.className("BurgerIngredient_ingredient__1TVf6");

    //private final String ingredientTabsLocatorFormatString = "//div[contains(@class, 'tab_tab__1SPyG')]//span[text()='%s']/..";
    private final String ingredientTabsLocatorFormatString = "//div[contains(@class, 'tab_tab')]/span[text()='%s']";
    private final String scrollToTabContainerScript = "arguments[0].scrollIntoView(true);";
    private final String scrollToSectionTabScript = "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});";

    private final static String BUN_TAG_NAME = "Булки";
    private final static String SAUCES_TAG_NAME = "Соусы";
    private final static String FILLINGS_TAG_NAME = "Начинки";

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @Step("Переход на страницу личного кабинета")
    public void linkToAccountClick() {
        wait.until(ExpectedConditions.elementToBeClickable(linkToAccountPage)).click();
    }

    @Step("Клик по кнопке `Войти в аккаунт`")
    public void enterToAccountButtonClick() {
        wait.until(ExpectedConditions.elementToBeClickable(enterToAccountButton)).click();
    }

    @Step("Переход на 'Булочки'")
    public void clickOnBunsTab() {
        clickTab(BUN_TAG_NAME);
    }

    @Step("Переход на 'Соусы'")
    public void clickOnSaucesTab() {
        clickTab(SAUCES_TAG_NAME);
    }

    @Step("Переход на 'Начинки'")
    public void clickOnFillingsTab() {
        clickTab(FILLINGS_TAG_NAME);
    }

    @Step("Клик по секции")
    private void clickTab(String tabName) {
        scrollToTabs();
        By tabsLocator = By.xpath(String.format(ingredientTabsLocatorFormatString, tabName));

        WebElement tab = wait.until(ExpectedConditions.elementToBeClickable(tabsLocator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", tab);

        wait.until(ExpectedConditions.textToBePresentInElementLocated(activeTab, tabName));
    }

    @Step("Скролл по контейнеру с вкладками")
    private void scrollToTabs() {
        WebElement tabsContainer = driver.findElement(tabContainer);
        wait.until(ExpectedConditions.presenceOfElementLocated(tabContainer));
        ((JavascriptExecutor) driver).executeScript(scrollToTabContainerScript, tabsContainer);
    }

    @Step("Скролл к заголовку секции")
    private void scrollToSection(String sectionType) {
        By sectionTitleLocator = By.xpath(String.format(sectionTitleFormatString, sectionType));
        WebElement sectionTitle = wait.until(ExpectedConditions.presenceOfElementLocated(sectionTitleLocator));
        ((JavascriptExecutor) driver).executeScript(scrollToSectionTabScript, sectionTitle);
    }

    @Step("Проверка активности раздела `Булки`")
    public void checkToppingBun() {
        checkTopping(BUN_TAG_NAME);
    }

    @Step("Проверка активности раздела `Соусы`")
    public void checkToppingSauce() {
        checkTopping(SAUCES_TAG_NAME);
    }

    @Step("Проверка активности раздела `Начинки`")
    public void checkToppingFilling() {
        checkTopping(FILLINGS_TAG_NAME);
    }

    @Step("Проверка активности раздела")
    private void checkTopping(String topping) {
        waitForTabActivation(topping);
        checkSectionTitle(topping);
        checkIngredientsPresence(topping, 2);
        //scrollToTabs();

        if (!isSectionActive(topping)) {
            switch (topping) {
                case BUN_TAG_NAME:
                    clickOnBunsTab();
                    break;
                case SAUCES_TAG_NAME:
                    clickOnSaucesTab();
                    break;
                case FILLINGS_TAG_NAME:
                    clickOnFillingsTab();
            }
        }
    }

    @Step("Ожидание активности раздела")
    private void waitForTabActivation(String expectedTabName) {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(activeTab, expectedTabName));

        String actualText = driver.findElement(activeTab).getText();
        Assert.isTrue(actualText.equals(expectedTabName),"Нужный раздел не активен");
    }

    @Step("Поиск отображающегося заголовка")
    private void checkSectionTitle(String expectedTitle) {
        List<WebElement> allTitles = driver.findElements(tabHeader);
        for (WebElement title : allTitles) {
            if (title.isDisplayed() && title.getText().equals(expectedTitle)) {
                return;
            }
        }
        Assert.isTrue(false,"Не нашли заголовок секции");
    }

    @Step("Проверка наличия ингредиентов")
    private void checkIngredientsPresence(String sectionType, int minIngredientsCount) {
        scrollToSection(sectionType);
        List<WebElement> ingredients = wait.until(ExpectedConditions.visibilityOfElementLocated(ingredientsList)).findElements(ingredientItem);
        Assert.isTrue(ingredients.size() >= minIngredientsCount,"Неуспешная проверка количества ингредиентов");
    }

    @Step("Получаем количество ингредиентов в секции")
    private int getIngredientsCountBySection(String sectionType) {
        scrollToSection(sectionType);
        List<WebElement> ingredients = wait.until(ExpectedConditions.visibilityOfElementLocated(ingredientsList)).findElements(ingredientItem);
        return ingredients.size();
    }

    @Step("Проверяем, что секция `Булки` активна")
    public boolean isBunsSectionActive() {
        return isSectionActive(BUN_TAG_NAME );
    }

    @Step("Проверяем, что секция `Соусы` активна")
    public boolean isSaucesSectionActive() {
        return isSectionActive(SAUCES_TAG_NAME);
    }

    @Step("Проверяем, что секция `Начинки` активна")
    public boolean isFillingsSectionActive() {
        return isSectionActive(FILLINGS_TAG_NAME);
    }

    @Step("Проверяем, что заголовок секции `Булки` отображается")
    public boolean isBunsSectionTitleDisplayed() {
        return isSectionTitleDisplayed(BUN_TAG_NAME);
    }

    @Step("Проверяем, что заголовок секции `Соусы` отображается")
    public boolean isSaucesSectionTitleDisplayed() {
        return isSectionTitleDisplayed(SAUCES_TAG_NAME);
    }

    @Step("Проверяем, что заголовок секции `Начинки` отображается")
    public boolean isFillingsSectionTitleDisplayed() {
        return isSectionTitleDisplayed(FILLINGS_TAG_NAME);
    }

    @Step("Получаем количество булок")
    public int getBunsCount() {
        return getIngredientsCountBySection(BUN_TAG_NAME);
    }

    @Step("Получаем количество соусов")
    public int getSaucesCount() {
        return getIngredientsCountBySection(SAUCES_TAG_NAME);
    }

    @Step("Получаем количество начинок")
    public int getFillingsCount() {
        return getIngredientsCountBySection(FILLINGS_TAG_NAME);
    }

    @Step("Проверяем, что секция активна")
    private boolean isSectionActive(String sectionName) {
        String currentActiveTab = driver.findElement(activeTab).getText();
        return currentActiveTab.equals(sectionName);
    }

    @Step("Проверяем, что заголовок секции отображается")
    private boolean isSectionTitleDisplayed(String sectionName) {
        By sectionLocator = By.xpath(String.format(sectionTitleFormatString, sectionName));
        return driver.findElement(sectionLocator).isDisplayed();
    }

    @Step("Проверяем, что открыта Главная страница")
    public boolean isOpen() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(mainHeader)).isDisplayed();
    }
}
