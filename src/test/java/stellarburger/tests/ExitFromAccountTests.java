package stellarburger.tests;

import io.qameta.allure.Epic;
import stellarburger.factories.BrowserFactory;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import stellarburger.steps.ExitFromAccountSteps;

@Epic("Выход из аккаунта")
public class ExitFromAccountTests {

    private WebDriver driver;
    private ExitFromAccountSteps steps;

    @Before
    public void setUp() {
        driver = BrowserFactory.getDriver(System.getProperty("browser", "yandex"));
        driver.manage().window().maximize();
        steps = new ExitFromAccountSteps(driver);
        steps.openMainPage();
    }

    @After
    public void tearDown() {
        if (driver != null) driver.quit();
    }

    @Test
    public void logoutFromPersonalAccountTest() throws InterruptedException {
        steps.goToPersonalAccount();
        steps.goToRegistration();

        String email = "user" + System.currentTimeMillis() + "@test.com";
        String password = "123456";
        steps.registerUser("Иван Иванов", email, password);

        steps.login(email, password);
        steps.goToPersonalAccount();

        steps.checkExitButtonIsDisplayed();
        steps.clickExitButton();

        steps.checkEnterButtonIsDisplayed();
    }
}