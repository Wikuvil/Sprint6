package tests;

import base.SetUp;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pages.HomePage;

public class LogosRedirectTests extends SetUp {

    @Test
    public void checkLogoScooter() {
        HomePage homePage = new HomePage(driver);
        Assertions.assertEquals(URL, homePage.checkUrlLogoScooter());
        // Редирект НЕ происходит, на вкладке Network не проходит запрос
    }

    @Test
    public void checkLogoYandex() {
        HomePage homePage = new HomePage(driver);
        Assertions.assertTrue(homePage.checkUrlLogoYandex().contains("ya.ru"));
    }
}
