package praktikum;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderTest {

    @RegisterExtension
    private DriverExtension extension = new DriverExtension();


    @Test
    @DisplayName("Заказ самоката")
    void makeOrderTest() {
        OrderPage orderPageObj = new OrderPage(extension.getDriver());
        MainPage mainPageObj = new MainPage(extension.getDriver());
        // Найти и нажать кнопку "Заказать"
        mainPageObj.orderScooter();
        //Заполняем форму заказа
        orderPageObj.fillInPersonalInfo();
        orderPageObj.fillInOrderInfo();
        //проверяем, что отобразился текст с успешно оформленным заказом
        assertTrue(orderPageObj.confirmOrder().isDisplayed());
        //проверяем, что отобразилась кнопка "Посмотреть статус"
        assertTrue(orderPageObj.getShowOrderStatusButton().isDisplayed());
    }

    @ParameterizedTest
    @EnumSource(MainPage.OrderEntryPoint.class)
    @DisplayName("Проверка точек входа для заказа самоката")
    void orderEntryPointTest(MainPage.OrderEntryPoint entryPoint){
        MainPage mainPageObj = new MainPage(extension.getDriver());

        // Кликаем по кнопке заказа
        mainPageObj.orderScooter(entryPoint.getLocator());

        // Проверяем, что окно заказа открылось
        mainPageObj.isOrderPageOpened();

        assertTrue(mainPageObj.isOrderPageOpened(),
                String.format("Окно заказа должно быть видимым через точку входа: %s", entryPoint));
    }
}
