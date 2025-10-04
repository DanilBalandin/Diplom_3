package object;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;

public class HomePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    // Личный кабинет
    private final By accountButton = By.xpath(".//p[contains(text(), 'Личный Кабинет')]");
    // Войти в аккаунт на главной странице
    private final By loginButtonOnHomePage = By.xpath(".//button[contains(text(), 'Войти в аккаунт')]");
    // Оформить заказ (когда уже залогинен)
    private final By orderButton = By.xpath("//button[contains(text(), 'Оформить заказ')]");


    // Разделы
    private final Map<String, By> sectionLocators = Map.of(
            "Булки", By.xpath(".//div[span[text()='Булки']]"),
            "Соусы", By.xpath(".//div[span[text()='Соусы']]"),
            "Начинки", By.xpath(".//div[span[text()='Начинки']]")
    );
    // Выбранные разделы
    private final Map<String, By> selectedSelectionLocators = Map.of(
            "Булки", By.xpath(".//div[contains(@class, 'tab_tab_type_current')]/span[text()='Булки']"),
            "Соусы", By.xpath(".//div[contains(@class, 'tab_tab_type_current')]/span[text()='Соусы']"),
            "Начинки", By.xpath(".//div[contains(@class, 'tab_tab_type_current')]/span[text()='Начинки']")
    );



    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    private void clickElement(By locator) {
        try {
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            element.click();
        } catch (Exception e) {
            System.out.println("Ошибка клика: " + e.getMessage());
            clickWithJavaScript(locator);
        }
    }

    private void clickWithJavaScript(By locator) {
        try {
            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        } catch (Exception e) {
            System.out.println("Ошибка JavaScript клика: " + e.getMessage());
            throw e;
        }
    }

    @Step("Нажатие на кнопку Войти в аккаунт на главной странице")
    public void clickLoginButtonOnHomePage() {
        clickElement(loginButtonOnHomePage);
    }

    @Step("Нажатие на кнопку личный кабинет на главной странице")
    public void clickAccountButton() {
        clickElement(accountButton);
    }

    @Step("Проверка отображения кнопки Оформить заказ")
    public boolean checkIsDisplayedOrderButton() {
        WebElement webElement = wait.until(ExpectedConditions.elementToBeClickable(orderButton));
        return webElement.isDisplayed();
    }



    @Step("Нажатие по разделу")
    public void clickConstructorSelection(String constructorPartitions) {
        By locator = sectionLocators.get(constructorPartitions);
        clickElement(locator);
    }


    @Step("Переход к разделам")
    public boolean checkSwitchConstructorSelection(String constructorPartitions) {
        By locator = selectedSelectionLocators.get(constructorPartitions);
        if (locator == null) {
            return false;
        }

        try {
            WebElement element = driver.findElement(locator);
            return element.isEnabled();
        } catch (Exception e) {
            return false;
        }
    }
}
