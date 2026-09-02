package praktikum;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static praktikum.EnvConfig.EXPLICIT_WAIT;

public class MainPage {

    private final WebDriver driver;
    List<WebElement> questions;
    //Аккордеон с вопросами о важном
    By accordionFAQ = By.cssSelector(".accordion__item");
    //Ответ на активный вопрос
    By answer = By.xpath("//div[@class='accordion__panel' and not(@hidden)]");

    //Ожидаемый текст вопросов-ответов из блока "Вопросы о важном"
    static final Map<String, String> EXPECTED_QA = new LinkedHashMap<>();

    static {
        EXPECTED_QA.put("Сколько это стоит? И как оплатить?", "Сутки — 400 рублей. Оплата курьеру — наличными или картой.");
        EXPECTED_QA.put("Хочу сразу несколько самокатов! Так можно?", "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.");
        EXPECTED_QA.put("Как рассчитывается время аренды?", "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.");
        EXPECTED_QA.put("Можно ли заказать самокат прямо на сегодня?", "Только начиная с завтрашнего дня. Но скоро станем расторопнее.");
        EXPECTED_QA.put("Можно ли продлить заказ или вернуть самокат раньше?", "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.");
        EXPECTED_QA.put("Вы привозите зарядку вместе с самокатом?", "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится.");
        EXPECTED_QA.put("Можно ли отменить заказ?", "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.");
        EXPECTED_QA.put("Я жизу за МКАДом, привезёте?", "Да, обязательно. Всем самокатов! И Москве, и Московской области.");
    }

    static final Map<String, String> ACTUAL_QA = new LinkedHashMap<>();

    //Локаторы двух точек входа
    public enum OrderEntryPoint {
        //Кнопка "Заказать" в header страницы
        HEADER(By.xpath("//*[@class='Button_Button__ra12g']")),
        //Кнопка "Заказать" в body страницы
        BODY(By.cssSelector("div.Home_FinishButton__1_cWm button"));
        //BODY(By.className("Button_Button__ra12g Button_UltraBig__UU3Lp"));

        private final By locator;

        OrderEntryPoint(By locator) {
            this.locator = locator;
        }

        public By getLocator() {
            return locator;
        }
    }

    //Находим аккордеон с вопросами на странице и скроллим до первого вопроса
    public void findAccordionQA() {
        questions = driver.findElements(accordionFAQ);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", questions.get(0));
    }

    //Проверяем соответствие вопросов
    public void collectActualQA() throws InterruptedException {
        for (WebElement question : questions) {
            String questionText = question.getText();
            question.click();
            new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_WAIT))
                    .until(ExpectedConditions.visibilityOf(driver.findElement(answer))); // Даем время на анимацию
            String answerText = driver.findElement(answer).getText();
            ACTUAL_QA.put(questionText, answerText);
        }
    }

    //Открыть окно заказа самоката
    public void orderScooter() {
        driver.findElement(OrderEntryPoint.HEADER.getLocator()).click();
    }

    //Открыть окно заказа самоката через указанную точку входа
    public void orderScooter(By entryPoint) {
        WebElement element;
        try {
            //Находим элемент
            element = driver.findElement(entryPoint);
            element.click();
        } catch (NullPointerException e) {
            //Скроллим до точки входа
            ((JavascriptExecutor) driver).executeScript(
                    "window.scrollTo({top: document.body.scrollHeight, behavior: 'smooth'});"
            );
            element = driver.findElement(entryPoint);
            element.click();
        }
    }

    //Проверяем открытие окна с вводом данных заказа
    public boolean isOrderPageOpened() {
        try {
            //Ждем загрузки окна с вводом данных заказа
            new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_WAIT))
                    .until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".Order_Header__BZXOb")));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }
}
