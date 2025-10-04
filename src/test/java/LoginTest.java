import accountProfile.Account;
import accountProfile.AccountSteps;
import constans.Url;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.restassured.response.Response;
import object.AuthorizationPage;
import object.HomePage;
import object.RegistrationPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import testAccountData.TestAccountBuilder;

import static org.junit.jupiter.api.Assertions.assertTrue;


public class LoginTest {

    WebDriver driver;
    Account register;
    AccountSteps steps;
    RegistrationPage registrationPage;
    HomePage homePage;
    AuthorizationPage authorizationPage;
    private String accessToken;

    @BeforeEach
    public void setUp() {

        String browser = System.getProperty("browser", "chrome");
        ChromeOptions options = new ChromeOptions();
        if (browser.equals("yandex")) {
            System.setProperty("webdriver.chrome.driver", "src/test/resources/yandexdriver.exe");
            options.setBinary("C:/Users/danil/AppData/Local/Yandex/YandexBrowser/Application/browser.exe");
        } else {
            WebDriverManager.chromedriver().setup();
        }
        driver = new ChromeDriver(options);
        driver.get(Url.URL);
        homePage = new HomePage(driver);
        registrationPage = new RegistrationPage(driver);
        authorizationPage = new AuthorizationPage(driver);
        steps = new AccountSteps();

        register = TestAccountBuilder.createRandomAccount();
    }

    //Сначала регистрируемся по АПИ, а потом авторизуемся через UI
    @DisplayName("Тест авторизации через Войти в аккаунт")
    @Test
    public void testLoginWithButtonBody() {
        steps.createNewUser(register);
        homePage.clickLoginButtonOnHomePage();
        authorizationPage.authorization(
                register.getEmail(),
                register.getPassword()
        );
        Response loginResponse = steps.authenticate(register);
        accessToken = loginResponse.jsonPath().getString("accessToken");

        assertTrue(homePage.checkIsDisplayedOrderButton());

    }
    @DisplayName("Тест авторизации через Личный кабинет")
    @Test
    public void testLoginWithButtonHeader() {
        steps.createNewUser(register);
        homePage.clickAccountButton();
        authorizationPage.authorization(
                register.getEmail(),
                register.getPassword()
        );
        Response loginResponse = steps.authenticate(register);
        accessToken = loginResponse.jsonPath().getString("accessToken");

        assertTrue(homePage.checkIsDisplayedOrderButton());

    }

    @DisplayName("Тест авторизации через Форму регистрации")
    @Test
    public void testLoginFromRegistrationPage() {
        steps.createNewUser(register);
        homePage.clickLoginButtonOnHomePage();
        registrationPage.navigateToRegistration();
        registrationPage.returnToLoginPage();
        authorizationPage.authorization(
                register.getEmail(),
                register.getPassword()
        );
        Response loginResponse = steps.authenticate(register);
        accessToken = loginResponse.jsonPath().getString("accessToken");

        assertTrue(homePage.checkIsDisplayedOrderButton());
    }

    @DisplayName("Тест авторизации через страницу восстановления пароля")
    @Test
    public void testLoginFromRecoveryPage() {
        steps.createNewUser(register);
        homePage.clickLoginButtonOnHomePage();
        authorizationPage.navigateToPasswordRecovery();
        authorizationPage.returnToLoginPage();

        authorizationPage.authorization(
                register.getEmail(),
                register.getPassword()
        );
        Response loginResponse = steps.authenticate(register);
        accessToken = loginResponse.jsonPath().getString("accessToken");

        assertTrue(homePage.checkIsDisplayedOrderButton());

    }

    @AfterEach
    public void tearDown() {

        if (accessToken != null) {
            try {
                steps.deleteAccount(accessToken);
            } catch (Exception e) {
                System.out.println("Ошибка при удалении пользователя: " + e.getMessage());
            }
        }

        if (driver != null) {
            driver.quit();
        }
    }
}
