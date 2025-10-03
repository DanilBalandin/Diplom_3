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

    private final By loginButtonOnHomePage =
            By.xpath(".//button[contains(text(), 'Войти в аккаунт')]");
    private final By orderButton = By.xpath(
            "//button[contains(text(), 'Оформить заказ')]");
    private final By accountButton = By.xpath(
            ".//p[contains(text(), 'Личный Кабинет')]");

    private final Map<String, By> partitionLocators = Map.of(
            "Булки", By.xpath(".//div[span[text()='Булки']]"),
            "Соусы", By.xpath(".//div[span[text()='Соусы']]"),
            "Начинки", By.xpath(".//div[span[text()='Начинки']]")
    );

    private final Map<String, By> selectedPartitionLocators = Map.of(
            "Булки", By.xpath(".//div [@class = 'tab_tab__1SPyG tab_tab_type_current__2BEPc pt-4 pr-10 pb-4 pl-10 noselect']/span[text()='Булки']"),
            "Соусы", By.xpath(".//div [@class = 'tab_tab__1SPyG tab_tab_type_current__2BEPc pt-4 pr-10 pb-4 pl-10 noselect']/span[text()='Соусы']"),
            "Начинки", By.xpath(".//div [@class = 'tab_tab__1SPyG tab_tab_type_current__2BEPc pt-4 pr-10 pb-4 pl-10 noselect']/span[text()='Начинки']")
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
    public void clickLoginButtonOnMainPage() {
        clickElement(loginButtonOnHomePage);
    }

    @Step("Нажатие на кнопку личный кабинет на главной странице")
    public void clickPersonalAccountButton() {
        clickElement(accountButton);
    }

    @Step("Проверка отображения кнопки Оформить заказ")
    public boolean checkIsDisplayedOrderButton() {
        WebElement webElement = wait.until(ExpectedConditions.elementToBeClickable(orderButton));
        return webElement.isDisplayed();
    }



    @Step("Нажатие по разделу")
    public void clickConstructorPartitions(String constructorPartitions) {
        By locator = partitionLocators.get(constructorPartitions);
        clickElement(locator);
    }


    @Step("Переход к разделам")
    public boolean checkSwitchConstructorPartitions(String constructorPartitions) {
        By locator = selectedPartitionLocators.get(constructorPartitions);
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
