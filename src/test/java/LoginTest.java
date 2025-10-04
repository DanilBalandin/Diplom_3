import accountProfile.Account;
import accountProfile.AccountSteps;
import constans.Url;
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
        driver = new ChromeDriver();
        driver.get(Url.URL);
        homePage = new HomePage(driver);
        registrationPage = new RegistrationPage(driver);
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
        authorizationPage.performAuthorization(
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
        homePage.clickPersonalAccountButton();
        authorizationPage.performAuthorization(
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
                steps.executeAccountRemoval(accessToken);
            } catch (Exception e) {
                System.out.println("Ошибка при удалении пользователя: " + e.getMessage());
            }
        }

        if (driver != null) {
            driver.quit();
        }
    }
}
