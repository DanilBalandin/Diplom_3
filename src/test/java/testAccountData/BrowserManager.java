package testAccountData;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


public class BrowserManager {

WebDriver driver;

    private static WebDriver setupChromeDriver() {
        WebDriverManager.chromedriver().setup();
        return new ChromeDriver();
    }

    private static WebDriver setupYandexDriver() {
        WebDriverManager yandexManager = WebDriverManager.getInstance("yandexdriver");
        yandexManager.setup();

        ChromeOptions options = new ChromeOptions();
        options.setBinary("C:/Users/danil/AppData/Local/Yandex/YandexBrowser/Application/browser.exe");

        return new ChromeDriver(options);
    }

    public static WebDriver createBrowser(String browserType) {
        switch (browserType.toLowerCase()) {
            case "yandex":
                return setupYandexDriver();
            case "chrome":
            default:
                return setupChromeDriver();
        }

    }


    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

}


