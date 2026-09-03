package praktikum;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static praktikum.EnvConfig.EXPLICIT_WAIT;

public class OrderPage {

    private final WebDriver driver;

    //Имя
    By nameInput = By.xpath("//input[@placeholder='* Имя']");
    //Фамилия
    By surnameInput = By.xpath("//input[@placeholder='* Фамилия']");
    //Адрес
    By addressInput = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    //Станция метро
    By metroInput = By.cssSelector(".select-search__input");
    //Выпадающий список станций метро
    By stationsList = By.cssSelector(".select-search__select");
    //Телефон
    By phoneInput = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    //Кнопка Далее
    By nextButton = By.className("Button_Middle__1CSJM");
    //Поле Дата
    By dateInput = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    //День в календаре
    By todayDate = By.cssSelector(".react-datepicker__day--today");
    //Поле Срок аренды
    By rentDuration = By.cssSelector(".Dropdown-control");
    //Выпадающее меню срока аренды
    By rentDropdownMenu = By.cssSelector(".Dropdown-menu");
    //Элемент выпадающего меню срока аренды
    By rentDurationOption = By.cssSelector(".Dropdown-option");
    //Цвет самоката
    By colorInput = By.id("grey");
    //Комментарий для курьера
    By commentInput = By.xpath("//input[@placeholder='Комментарий для курьера']");
    //Кнопка "Заказать"
    By orderButton = By.xpath("//div[@class='Order_Buttons__1xGrp']//button[contains(text(), 'Заказать')]");
    //Заголовок модального окна подтверждения
    By confirmModalHeader = By.cssSelector(".Order_ModalHeader__3FDaJ");
    //Кнопка Да
    By confirmButton = By.xpath("//button[contains(text(), 'Да')]");
    //Текст с успешно оформленным заказом
    By successOrderText = By.cssSelector(".Order_Text__2broi");
    //Кнопка "Посмотреть статус"
    //By showOrderStatusButton = By.cssSelector("div.Order_NextButton__1_rCA button");

    By showOrderStatusButton = By.className("Button_Middle__1CSJM");

    public void fillInPersonalInfo() {
        driver.findElement(nameInput).sendKeys("Акакий");
        driver.findElement(surnameInput).sendKeys("Куролесов");
        driver.findElement(addressInput).sendKeys("ул. Ленина, д.1");
        driver.findElement(metroInput).click();
        driver.findElement(metroInput).sendKeys("Библиотека имени Ленина");
        driver.findElement(stationsList).click();
        driver.findElement(phoneInput).sendKeys("+79040315233");
        driver.findElement(nextButton).click();
    }

    public void fillInOrderInfo() {
        //кликаем на сегодняшний день
        driver.findElement(dateInput).click();
        driver.findElement(todayDate).click();
        //Длительность аренды, клик на выпадающий список
        driver.findElement(rentDuration).click();
        // Ждем появления опций
        new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_WAIT))
                .until(ExpectedConditions.visibilityOfElementLocated(rentDropdownMenu));
        driver.findElement(rentDurationOption).click();
        driver.findElement(colorInput).click();
        driver.findElement(commentInput).sendKeys("Без комментариев");
        driver.findElement(orderButton).click();

    }

    public WebElement confirmOrder() {
        //Ждем появления модального окна с подтверждением
        new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_WAIT))
                .until(ExpectedConditions.visibilityOfElementLocated(confirmModalHeader));
        driver.findElement(confirmButton).click();

        return driver.findElement(successOrderText);
    }

    public WebElement getShowOrderStatusButton(){
        return driver.findElement(showOrderStatusButton);
    }
    


    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }

}
