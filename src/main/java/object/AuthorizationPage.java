package object;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AuthorizationPage extends HomePage {

    // Короче с локаторами нужно будет поиграться. Пока оставляю так, но как буду запускать тесты - буду менять скорее всего
    // Поле ввода адреса электронной почты
    private final By emailInput = By.xpath(".//input[@name = 'name']");
    // Поле ввода пароля
    private final By passwordInput = By.xpath(".//input[@name= 'Пароль']");
    // Кнопка отправки формы входа
    private final By submitButton = By.xpath(".//button[text() ='Войти']");
    // Ссылка на восстановление пароля
    private final By passwordRecoveryLink = By.xpath(".//a[text() = 'Восстановить пароль']");
    // Ссылка на авторизацию На странице восстановления пароля
    private final By loginNavigationLink = By.xpath(".//a [text() = 'Войти']");

    public AuthorizationPage(WebDriver driver) {
        super(driver);
    }

    @Step("Выполнить авторизацию с учетными данными")
    public void authorization(String email, String password) {
        inputEmailAddress(email);
        inputPassword(password);
        submitAuthorization();
    }

    @Step("Ввести адрес электронной почты")
    public void inputEmailAddress(String email) {
        WebElement emailElement = wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput));
        emailElement.clear();
        emailElement.sendKeys(email);
    }

    @Step("Ввести пароль")
    public void inputPassword(String password) {
        WebElement passwordElement = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput));
        passwordElement.clear();
        passwordElement.sendKeys(password);
    }

    @Step("Отправить форму входа")
    public void submitAuthorization() {
        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(submitButton));
        loginButton.click();
    }

    @Step("Перейти к восстановлению пароля")
    public void navigateToPasswordRecovery() {
        WebElement recoveryLink = wait.until(ExpectedConditions.elementToBeClickable(passwordRecoveryLink));
        recoveryLink.click();
    }

    @Step("Вернуться на страницу авторизации")
    public void returnToLoginPage() {
        WebElement loginLink = wait.until(ExpectedConditions.elementToBeClickable(loginNavigationLink));
        loginLink.click();
    }
}
