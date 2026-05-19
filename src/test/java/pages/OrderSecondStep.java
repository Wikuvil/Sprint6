package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class OrderSecondStep {
    private WebDriver driver;

    // Селектор поля "Когда привезти самокат"
    private By dateField = By.xpath(".//input[@placeholder='* Когда привезти самокат']");
    // Селектор кнопки "Срок аренды"
    private By rentTypesListButton = By.cssSelector("div span[class='Dropdown-arrow']");
    // Селектор типа аренды из списка "Срок аренды"
    private By optionRentType = By.cssSelector(".Dropdown-menu div");
    // Селектор варианта "серая безысходность" чек-бокса "Цвет самоката"
    private By colorGreyCheckBox = By.xpath(".//input[@id='grey']");
    // Селектор поля "Комментарий для курьера"
    private By commentForCourierField = By.xpath(".//input[@placeholder='Комментарий для курьера']");
    // Селектор кнопки "Заказать"
    private By orderButton = By.cssSelector(".Button_Button__ra12g.Button_Middle__1CSJM:nth-of-type(2)");
    // Селектор кнопки "Да" в окне подтверждения заказа
    private By confirmOrderButton = By.xpath(".//button[contains(@class,'Button_Button__ra12g Button_Middle__1CSJM') and text()='Да']");
    // Селектор поля "Заказ оформлен" в окне подтвержденного заказа
    private By confirmedOrderField = By.xpath("//div[contains(@class,'Order_ModalHeader') and contains(text(),'Заказ оформлен')]");

    public OrderSecondStep(WebDriver driver) {
        this.driver = driver;
    }

    public void setDateField(String date){
        driver.findElement(dateField).sendKeys(date);
    }

    public void clickRentTypesListButton(){
        driver.findElement(rentTypesListButton).click();
    }

    public void clickFirstOptionRentType(){
        List<WebElement> options = driver.findElements(optionRentType);
        options.get(0).click();
    }
    public void clickColorGreyCheckBox(){
        driver.findElement(colorGreyCheckBox).click();
    }

    public void setCommentForCourierField(String comment){
        driver.findElement(commentForCourierField).sendKeys(comment);
    }

    public void clickOrderButton(){
        driver.findElement(orderButton).click();
    }

    public void clickConfirmOrderButton(){
        driver.findElement(confirmOrderButton).click();
    }

    public String getConfirmedOrderField(){
        return driver.findElement(confirmedOrderField).getText();
    }

    public void stepSecondOrderPage(String date, String comment){
        setDateField(date);
        clickRentTypesListButton();
        clickFirstOptionRentType();
        clickColorGreyCheckBox();
        setCommentForCourierField(comment);
        clickOrderButton();
    }
}
