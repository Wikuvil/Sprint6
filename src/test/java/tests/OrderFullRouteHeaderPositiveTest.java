package tests;

import base.SetUp;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import pages.HomePage;
import pages.OrderFirstStep;
import pages.OrderSecondStep;
import java.util.stream.Stream;

public class OrderFullRouteHeaderPositiveTest extends SetUp {

    private static Stream<Arguments> userTestData() {
        return Stream.of(
                Arguments.of("Александр", "Александров", "Москва", "81234567890", "01.01.2026", "Комментарий для души"),
                Arguments.of("Иоанна", "Васильевна", "Питер", "89994567890", "31.12.2025", "Комментарий просто так")
        );
    }

    @ParameterizedTest
    @MethodSource("userTestData")
    public void checkOrderHeaderButtonTest(String name, String surname, String address, String phone, String date, String comment) {
        HomePage homePage = new HomePage(driver);
        OrderFirstStep orderFirstStep = new OrderFirstStep(driver);
        OrderSecondStep orderSecondStep = new OrderSecondStep(driver);
        homePage.clickOrderHeader();
        orderFirstStep.stepFirstOrderPage(name, surname, address, phone);
        orderSecondStep.stepSecondOrderPage(date, comment);
        orderSecondStep.clickConfirmOrderButton();
        Assertions.assertTrue(orderSecondStep.getConfirmedOrderField().contains("Заказ оформлен"), "Текст успешного оформления заказа не отображается");
    }
}
