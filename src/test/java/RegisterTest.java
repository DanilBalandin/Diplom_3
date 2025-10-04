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

import static java.net.HttpURLConnection.HTTP_OK;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegisterTest {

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
    //Генерим креды аккаунта через билдер, забираем через геттеры. Проверяем через АПИ, что аккаунт создался (авторизуемся), сохраняем токен для удаления.
    @DisplayName("Регистрация пользователя")
    @Test
    public void registerTest()  {
        homePage.clickLoginButtonOnHomePage();
        registrationPage.navigateToRegistration();
        registrationPage.completeRegistrationForm(
                register.getName(),
                register.getEmail(),
                register.getPassword()
        );

        Response loginResponse = steps.authenticate(register);
        loginResponse.then()
                .assertThat().body("success", equalTo(true))
                .statusCode(HTTP_OK);

        accessToken = loginResponse.jsonPath().getString("accessToken");
    }

    @DisplayName("Безуспешная регистрация пользователя")
    @Test
    public void registerTestInvalidPassword()  {
        homePage.clickLoginButtonOnHomePage();
        registrationPage.navigateToRegistration();
        registrationPage.completeRegistrationForm(
                register.getName(),
                register.getEmail(),
                "1234"
        );

        assertTrue(registrationPage.isPasswordErrorDisplayed());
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
