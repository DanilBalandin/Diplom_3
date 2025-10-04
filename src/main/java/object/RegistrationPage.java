package object;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class RegistrationPage extends HomePage {

// Короче с локаторами нужно будет поиграться. Пока оставляю так, но как буду запускать тесты - буду менять скорее всего
    //Кнопка перехода к регистрации со страницы входа
    private final By registrationLink = By.xpath(".//a[@class='Auth_link__1fOlj' and  @href = '/register']");
    //button[contains(text(), 'Зарегистрироваться')]
    private final By firstNameInput = By.xpath(".//label[text() = 'Имя']/following-sibling::input");
    //button[contains(text(), 'Зарегистрироваться')]
    private final By emailRegistrationInput = By.xpath(".//label[text() = 'Email']/following-sibling::input");
    //Поле ввода пароля
    private final By passwordRegistrationInput = By.xpath(".//label[text() = 'Пароль']/following-sibling::input");
    //Кнопка регистрации
    private final By submitRegistrationButton = By.xpath("//button[contains(text(), 'Зарегистрироваться')]");
    //Ошибка при вводе пароля
    private final By passwordErrorText = By.xpath(".//p [text() = 'Некорректный пароль']");
    //Кнопка войти на странице регистрации
    private final By loginNavigationLink = By.xpath(".//a[@class = 'Auth_link__1fOlj']");

    public RegistrationPage(WebDriver driver) {
        super(driver);
    }

    @Step("Перейти к процессу регистрации")
    public void navigateToRegistration() {
        WebElement registerLink = wait.until(ExpectedConditions.elementToBeClickable(registrationLink));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", registerLink);
        registerLink.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput));
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailRegistrationInput));
    }

    @Step("Заполнить регистрационную форму")
    public void completeRegistrationForm(String firstName, String email, String password) {
        provideFirstName(firstName);
        provideEmailAddress(email);
        providePassword(password);
        submitRegistrationForm();
    }

    @Step("Указать имя пользователя")
    public void provideFirstName(String firstName) {
        WebElement nameField = wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput));
        nameField.clear();
        nameField.sendKeys(firstName);
    }

    @Step("Указать email для регистрации")
    public void provideEmailAddress(String email) {
        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(emailRegistrationInput));
        emailField.clear();
        emailField.sendKeys(email);
    }

    @Step("Создать пароль")
    public void providePassword(String password) {
        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordRegistrationInput));
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    @Step("Подтвердить регистрацию")
    public void submitRegistrationForm() {
        WebElement registerButton = wait.until(ExpectedConditions.elementToBeClickable(submitRegistrationButton));
        registerButton.click();
    }

    @Step("Проверить наличие сообщения о некорректном пароле")
    public boolean isPasswordErrorDisplayed() {
        try {
            WebElement errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordErrorText));
            return errorElement.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Вернуться к странице входа")
    public void returnToLoginPage() {
        WebElement loginLink = wait.until(ExpectedConditions.elementToBeClickable(loginNavigationLink));
        loginLink.click();
    }
}
