package praktikum;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static praktikum.EnvConfig.BASE_URL;
import static praktikum.EnvConfig.EXPLICIT_WAIT;

public class DriverFactory {

    private WebDriver driver;
    private WebDriverWait wait;

    // Создаём драйвер для браузера
    void setUpDriver() {
        driver = new FirefoxDriver();
    }

    void openPage() {
        driver.get(BASE_URL);
        wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_WAIT));
        acceptCookies();
    }

    void tearDown() {
        // Закрой браузер
        driver.quit();
    }

    private void acceptCookies() {
        try {
            WebElement cookieButton = wait.until(
                    ExpectedConditions.elementToBeClickable(By.id("rcc-confirm-button"))
            );
            cookieButton.click();
        } catch (Exception e) {
            System.out.println("Окно с куками уже закрыто");
        }
    }

    public WebDriver getDriver() {
        return driver;
    }

    public WebDriverWait getWait() {
        return wait;
    }
}
