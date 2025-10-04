import constans.Url;
import io.github.bonigarcia.wdm.WebDriverManager;
import object.HomePage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


import static org.junit.jupiter.api.Assertions.assertTrue;

public class SectionTest {

    WebDriver driver;
    HomePage homePage;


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
    }

    //Переход к разделу "Булки". Однако когда открывается страница, сразу открывается этот раздел
    //Тогда перейдем сначала в другой раздел, а потом обратно
    @DisplayName("Переход к разделу Булки")
    @Test
    public void testBunSection() {
        homePage.clickConstructorSelection("Соусы");
        homePage.clickConstructorSelection("Булки");
        assertTrue(homePage.checkSwitchConstructorSelection("Булки"));
    }

    @DisplayName("Переход к разделу Соусы")
    @Test
    public void testSauceSection() {
        homePage.clickConstructorSelection("Соусы");
        assertTrue(homePage.checkSwitchConstructorSelection("Соусы"));
    }

    @DisplayName("Переход к разделу Начинки")
    @Test
    public void testFillingsSection() {
        homePage.clickConstructorSelection("Начинки");
        assertTrue(homePage.checkSwitchConstructorSelection("Начинки"));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
