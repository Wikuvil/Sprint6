package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class OrderFirstStep {
    private WebDriver driver;

    // Селектор поля "Имя"
    private By nameField = By.cssSelector("div input[placeholder='* Имя']");
    // Селектор поля "Фамилия"
    private By surnameField = By.cssSelector("div input[placeholder='* Фамилия']");
    // Селектор поля "Адрес: куда привезти заказ"
    private By addressField = By.cssSelector("div input[placeholder='* Адрес: куда привезти заказ']");
    // Селектор поля "Станция метро"
    private By metroStationField = By.cssSelector("div input[placeholder='* Станция метро']");
    // Селектор станции метро из списка "Станция метро"
    private By optionMetroStation = By.cssSelector(".select-search__select div");
    // Селектор поля "Телефон: на него позвонит курьер"
    private By phoneField = By.cssSelector("div input[placeholder='* Телефон: на него позвонит курьер']");

    // Селектор сообщения об ошибке при некорректном вводе поля "Имя"
    private By errorNameField = By.xpath("//div[contains(text(),'Введите корректное имя')]");
    // Селектор сообщения об ошибке при некорректном вводе поля "Фамилия"
    private By errorSurnameField = By.xpath("//div[contains(text(),'Введите корректную фамилию')]");
    // Селектор сообщения об ошибке при некорректном вводе поля "Адрес: куда привезти заказ"
    private By errorAddressField = By.xpath("//div[contains(text(),'Введите корректный адрес')]");
    // Селектор сообщения об ошибке при некорректном вводе поля "Станция метро"
    private By errorMetroStationField = By.xpath("//div[contains(text(),'Выберите станцию')]");
    // Селектор сообщения об ошибке при некорректном вводе поля "Телефон: на него позвонит курьер"
    private By errorPhoneField = By.xpath("//div[contains(text(),'Введите корректный номер')]");

    // Селектор кнопки "Далее"
    private By nextButton = By.xpath(".//button[text()='Далее']");

    public OrderFirstStep(WebDriver driver) {
        this.driver = driver;
    }

    public void setNameField(String name){
        driver.findElement(nameField).sendKeys(name);
    }

    public String getErrorNameField(){
        return driver.findElement(errorNameField).getText();
    }

    public void setSurnameField(String surname){
        driver.findElement(surnameField).sendKeys(surname);
    }

    public String getErrorSurnameField(){
        return driver.findElement(errorSurnameField).getText();
    }

    public void setAddressField(String address){
        driver.findElement(addressField).sendKeys(address);
    }

    public String getErrorAddressField(){
        return driver.findElement(errorAddressField).getText();
    }

    public void clickMetroStation(){
        driver.findElement(metroStationField).click();
    }

    public String getErrorMetroStationField(){
        return driver.findElement(errorMetroStationField).getText();
    }

    public void clickFirstOptionMetroStation(){
        List<WebElement> options = driver.findElements(optionMetroStation);
        options.get(0).click();
    }

    public void setPhoneField(String phone){
        driver.findElement(phoneField).sendKeys(phone);
    }

    public String getErrorPhoneField(){
        return driver.findElement(errorPhoneField).getText();
    }

    public void clickNextButton(){
        driver.findElement(nextButton).click();
    }

    public void stepFirstOrderPage(String name, String surname, String address, String phone){
        setNameField(name);
        setSurnameField(surname);
        setAddressField(address);
        clickMetroStation();
        clickFirstOptionMetroStation();
        setPhoneField(phone);
        clickNextButton();
    }
}
