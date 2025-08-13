package stellarburger.tests;

import io.qameta.allure.Epic;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import stellarburger.factories.BrowserFactory;
import stellarburger.steps.LoginSteps;

@Epic("Авторизация")
public class LoginTests {

    private WebDriver driver;
    private LoginSteps steps;

    @Before
    public void setUp() {
        driver = BrowserFactory.getDriver("chrome");
        driver.manage().window().maximize();
        steps = new LoginSteps(driver);
        steps.openMainPage();
    }

    @After
    public void tearDown() {
        if (driver != null) driver.quit();
    }

    @Test
    public void testLoginPersonalAccountButton() {
        steps.clickPersonalAccount();
        steps.checkEnterButtonIsDisplayed(); // Проверка через Assert внутри шага
    }

    @Test
    public void testLoginEnterAccountButton() {
        steps.clickEnterAccountButton();
        steps.checkEnterButtonIsDisplayed();
    }

    @Test
    public void testLoginOnRegisterPage() {
        steps.clickEnterAccountButton();
        steps.clickRegisterButton();
        steps.registerPageClickEnterButton();
        steps.checkEnterButtonIsDisplayed();
    }

    @Test
    public void testLoginViaRestorePasswordPage() {
        steps.clickEnterAccountButton();
        steps.clickRestorePasswordButton();
        steps.restorePasswordPageClickEnterButton();
        steps.checkEnterButtonIsDisplayed();
    }
}
