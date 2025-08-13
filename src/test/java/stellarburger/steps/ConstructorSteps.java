package stellarburger.steps;

import io.qameta.allure.Step;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import stellarburger.pageobjects.StellarBurgerMainPage;


public class ConstructorSteps {

    private WebDriver driver;
    private StellarBurgerMainPage mainPage;

    public ConstructorSteps(WebDriver driver) {
        this.driver = driver;
        this.mainPage = new StellarBurgerMainPage(driver);
    }

    @Step("Открываем главную страницу Stellar Burger")
    public void openMainPage() {
        driver.get("https://stellarburgers.nomoreparties.site/");
    }

    @Step("Кликаем на вкладку Начинки")
    public void clickFillingsTab() {
        mainPage.clickFillingsTab();
    }

    @Step("Кликаем на вкладку Булки")
    public void clickBunsTab() {
        mainPage.clickBunsTab();
    }

    @Step("Кликаем на вкладку Соусы")
    public void clickSaucesTab() {
        mainPage.clickSaucesTab();
    }

    @Step("Проверяем, что вкладка Булки активна")
    public void checkBunsTabIsActive() {
        Assert.assertTrue("Вкладка Булки должна быть активна", mainPage.isBunsTabActive());
    }

    @Step("Проверяем, что вкладка Соусы активна")
    public void checkSaucesTabIsActive() {
        Assert.assertTrue("Вкладка Соусы должна быть активна", mainPage.isSaucesTabActive());
    }

    @Step("Проверяем, что заголовок Булки виден")
    public void checkBunsHeaderIsVisible() {
        Assert.assertTrue("Заголовок Булки должен быть виден", mainPage.isBunsHeaderVisible());
    }

    @Step("Проверяем, что заголовок Соусы виден")
    public void checkSaucesHeaderIsVisible() {
        Assert.assertTrue("Заголовок Соусы должен быть виден", mainPage.isSaucesHeaderVisible());
    }

    @Step("Проверяем, что заголовок Начинки виден")
    public void checkFillingsHeaderIsVisible() {
        Assert.assertTrue("Заголовок Начинки должен быть виден", mainPage.isFillingsHeaderVisible());
    }

    @Step("Проверяем, что вкладка Начинки активна")
    public void checkFillingsTabIsActive() {
        Assert.assertTrue("Вкладка Начинки должна быть активна", mainPage.isFillingsTabActive());
    }
}