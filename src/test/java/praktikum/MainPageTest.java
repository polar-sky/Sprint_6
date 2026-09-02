package praktikum;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static praktikum.MainPage.ACTUAL_QA;
import static praktikum.MainPage.EXPECTED_QA;

public class MainPageTest {

    @RegisterExtension
    private DriverExtension extension = new DriverExtension();

    @Test
    @DisplayName("Проверка блока 'Важные вопросы'")
    void faqTest() throws InterruptedException {
        MainPage mainPageObj = new MainPage(extension.getDriver());
        mainPageObj.findAccordionQA();
        mainPageObj.collectActualQA();
        //проверяем, что фактические вопросы и ответы совпадают с ожидаемыми
        assertEquals(EXPECTED_QA, ACTUAL_QA);
    }

}

