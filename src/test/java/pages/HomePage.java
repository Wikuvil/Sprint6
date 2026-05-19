package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class HomePage {
    private WebDriver driver;

    // Селектор кнопки заказа в хедере
    private By orderButtonHeader = By.cssSelector("div.Header_Header__214zg > div.Header_Nav__AGCXC > button.Button_Button__ra12g");
    // Селектор кнопки заказа в теле
    private By orderButtonBody = By.cssSelector(".Button_Button__ra12g.Button_Middle__1CSJM");
    // Селектор списка вопросов
    private By questionsList = By.cssSelector(".Home_FAQ__3uVm4>div>div>div>div");
    // Селектор списка ответов
    private By answersList = By.cssSelector(".accordion__panel p");
    // -- Локатор, который ищет изображения логотипа самоката
    private By logoScooter = By.cssSelector(".Header_LogoScooter__3lsAR");
    // -- Локатор, который ищет логотип яндекса
    private By logoYandex = By.cssSelector(".Header_LogoYandex__3TSOI");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public String checkUrlLogoScooter(){
        driver.findElement(logoScooter).click();
        return driver.getCurrentUrl();
    }

    public String checkUrlLogoYandex() {
        String currentWindow = driver.getWindowHandle();
        driver.findElement(logoYandex).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        String newTab = driver.getWindowHandles().stream()
                .filter(handle -> !handle.equals(currentWindow))
                .findFirst()
                .orElseThrow();
        driver.switchTo().window(newTab);
        wait.until(ExpectedConditions.urlContains("ya"));
        return driver.getCurrentUrl();
//        driver.findElement(logoYandex).click();
//        String newTab = driver.getWindowHandles().stream().skip(1).findFirst().orElseThrow();
//        driver.switchTo().window(newTab);
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//        wait.until(ExpectedConditions.urlContains("yandex"));
//        return driver.getCurrentUrl();
    }

    public void scrollToElement(WebElement element){
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", element);
    }

    public void scrollToElement(By element){
        WebElement webElement = driver.findElement(element);
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", webElement);
    }

    public void clickOrderHeader(){
        driver.findElement(orderButtonHeader).click();
    }

    public void clickOrderBody(){
        scrollToElement(orderButtonBody);
        driver.findElement(orderButtonBody).click();
    }

    public void clickQuestionIndex(int index){
        List<WebElement> questions = driver.findElements(questionsList);
        WebElement question = questions.get(index);
        scrollToElement(question);
        question.click();
    }

    public String getAnswerIndex(int index){
        List<WebElement> answers = driver.findElements(answersList);
        return answers.get(index).getText();
    }
}
