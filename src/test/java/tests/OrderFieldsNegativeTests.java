package tests;

import base.SetUp;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pages.HomePage;
import pages.OrderFirstStep;

public class OrderFieldsNegativeTests extends SetUp {

    @ParameterizedTest
    @ValueSource(strings = {"TEST", " "})
    public void checkNameField(String name) {
        HomePage homePage = new HomePage(driver);
        OrderFirstStep orderFirstStep = new OrderFirstStep(driver);
        homePage.clickOrderHeader();
        orderFirstStep.setNameField(name);
        orderFirstStep.clickNextButton();
        Assertions.assertEquals("Введите корректное имя", orderFirstStep.getErrorNameField());
    }

    @ParameterizedTest
    @ValueSource(strings = {"TEST", " "})
    public void checkSurnameField(String surname) {
        HomePage homePage = new HomePage(driver);
        OrderFirstStep orderFirstStep = new OrderFirstStep(driver);
        homePage.clickOrderHeader();
        orderFirstStep.setSurnameField(surname);
        orderFirstStep.clickNextButton();
        Assertions.assertEquals("Введите корректную фамилию", orderFirstStep.getErrorSurnameField());
    }

    @ParameterizedTest
    @ValueSource(strings = {"TEST", "*"})
    public void checkAddressField(String adress) {
        HomePage homePage = new HomePage(driver);
        OrderFirstStep orderFirstStep = new OrderFirstStep(driver);
        homePage.clickOrderHeader();
        orderFirstStep.setAddressField(adress);
        orderFirstStep.clickNextButton();
        Assertions.assertEquals("Введите корректный адрес", orderFirstStep.getErrorAddressField());
    }

    @Test
    public void checkMetroStationField() {
        HomePage homePage = new HomePage(driver);
        OrderFirstStep orderFirstStep = new OrderFirstStep(driver);
        homePage.clickOrderHeader();
        orderFirstStep.clickNextButton();
        Assertions.assertEquals("Выберите станцию", orderFirstStep.getErrorMetroStationField());
    }

    @ParameterizedTest
    @ValueSource(strings = {"TEST", " "})
    public void checkTelephoneField(String phone) {
        HomePage homePage = new HomePage(driver);
        OrderFirstStep orderFirstStep = new OrderFirstStep(driver);
        homePage.clickOrderHeader();
        orderFirstStep.setPhoneField(phone);
        orderFirstStep.clickNextButton();
        Assertions.assertEquals("Введите корректный номер", orderFirstStep.getErrorPhoneField());
    }
}
