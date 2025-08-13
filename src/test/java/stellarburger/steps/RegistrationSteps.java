package stellarburger.steps;

import io.qameta.allure.Step;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import stellarburger.pageobjects.StellarBurgerLoginPage;
import stellarburger.pageobjects.StellarBurgerMainPage;
import stellarburger.pageobjects.StellarBurgerRegisterPage;

public class RegistrationSteps {

    private WebDriver driver;
    private StellarBurgerMainPage mainPage;
    private StellarBurgerLoginPage loginPage;
    private StellarBurgerRegisterPage registerPage;

    public RegistrationSteps(WebDriver driver) {
        this.driver = driver;
        mainPage = new StellarBurgerMainPage(driver);
        loginPage = new StellarBurgerLoginPage(driver);
        registerPage = new StellarBurgerRegisterPage(driver);
    }

    @Step("Открываем главную страницу")
    public void openMainPage() {
        driver.get("https://stellarburgers.nomoreparties.site/");
    }

    @Step("Переходим в Личный кабинет")
    public void clickPersonalAccount() {
        mainPage.clickOnPersonalAccount();
    }

    @Step("Переходим на страницу регистрации")
    public void clickRegisterButton() {
        loginPage.clickRegisterButton();
    }

    @Step("Регистрируем пользователя: имя {0}, email {1}, пароль {2}")
    public void registerUser(String name, String email, String password) {
        registerPage.registration(name, email, password);
    }

    @Step("Проверяем, что кнопка 'Войти' отображается")
    public void checkEnterButtonIsDisplayed() {
        Assert.assertTrue("Кнопка 'Войти' должна отображаться", loginPage.enterButtonIsDisplayed());
    }

    @Step("Проверяем, что отображается ошибка о неверном пароле")
    public void checkWrongPasswordIsDisplayed() {
        Assert.assertTrue("Ошибка о неверном пароле должна отображаться", registerPage.wrongPasswordIsDisplayed());
    }
}
