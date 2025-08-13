package stellarburger.tests;

import io.qameta.allure.Epic;
import stellarburger.factories.BrowserFactory;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import stellarburger.steps.PersonalAccountSteps;

@Epic("Личный кабинет")
public class PersonalAccountTests {

    private WebDriver driver;
    private PersonalAccountSteps steps;

    @Before
    public void setUp() {
        driver = BrowserFactory.getDriver(System.getProperty("browser", "yandex"));
        driver.manage().window().maximize();
        steps = new PersonalAccountSteps(driver);
        steps.openMainPage();
    }

    @After
    public void tearDown() {
        if (driver != null) driver.quit();
    }

    @Test
    public void checkNavigationToPersonalAccount() {
        steps.clickPersonalAccount();
        steps.checkEnterButtonIsDisplayed(); // Assert уже внутри метода
    }

    @Test
    public void shouldOpenConstructorWhenClickFromPersonalAccount() {
        steps.clickPersonalAccount();
        steps.clickConstructorButton();
        steps.checkConstructorLogoIsDisplayed(); // Assert уже внутри метода
    }
}