package stellarburger.steps;

import io.qameta.allure.Step;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import stellarburger.pageobjects.StellarBurgerLoginPage;
import stellarburger.pageobjects.StellarBurgerMainPage;

public class PersonalAccountSteps {

    private WebDriver driver;
    private StellarBurgerMainPage mainPage;
    private StellarBurgerLoginPage loginPage;

    public PersonalAccountSteps(WebDriver driver) {
        this.driver = driver;
        mainPage = new StellarBurgerMainPage(driver);
        loginPage = new StellarBurgerLoginPage(driver);
    }

    @Step("Открываем главную страницу")
    public void openMainPage() {
        driver.get("https://stellarburgers.nomoreparties.site/");
    }

    @Step("Переходим в Личный кабинет")
    public void clickPersonalAccount() {
        mainPage.clickOnPersonalAccount();
    }

    @Step("Проверяем, что кнопка Войти отображается")
    public void checkEnterButtonIsDisplayed() {
        Assert.assertTrue("Кнопка Войти должна отображаться", loginPage.enterButtonIsDisplayed());
    }

    @Step("Переходим в конструктор из страницы входа")
    public void clickConstructorButton() {
        loginPage.clickConstructorButton();
    }

    @Step("Проверяем, что логотип конструктора отображается")
    public void checkConstructorLogoIsDisplayed() {
        Assert.assertTrue("Логотип конструктора должен отображаться", mainPage.constructorLogoIsDisplayed());
    }
}
