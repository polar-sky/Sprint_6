package praktikum;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static praktikum.EnvConfig.EXPLICIT_WAIT;

public class MainPage {

    private final WebDriver driver;
    List<WebElement> questions;
    //Аккордеон с вопросами о важном
    By accordionFAQ = By.cssSelector(".accordion__item");
    //Ответ на активный вопрос
    By answer = By.xpath("//div[@class='accordion__panel' and not(@hidden)]");

    //Локаторы двух точек входа
    public enum OrderEntryPoint {
        //Кнопка "Заказать" в header страницы
        HEADER(By.xpath("//*[@class='Button_Button__ra12g']")),
        //Кнопка "Заказать" в body страницы
        BODY(By.cssSelector("div.Home_FinishButton__1_cWm button"));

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

    //Находим ответ на вопрос
    public String getAnswerForQuestion(String expectedQuestion) {
        //Ищем вопросы на странице
        findAccordionQA();
        // Ищем нужный вопрос
        for (WebElement question : questions) {
            String currentQuestionText = question.getText();

            if (currentQuestionText.equals(expectedQuestion)) {
                // Кликаем по вопросу
                question.click();
                //Ждем появления ответа
                new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_WAIT))
                        .until(ExpectedConditions.visibilityOf(driver.findElement(answer)));
            }
        }
        return driver.findElement(answer).getText();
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
