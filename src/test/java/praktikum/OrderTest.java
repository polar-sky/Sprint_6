package praktikum;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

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
    }

}
