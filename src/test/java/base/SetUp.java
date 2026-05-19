package base;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;


public class SetUp {

    protected WebDriver driver;
    protected static final String URL = "https://qa-scooter.education-services.ru/";

    @BeforeEach
    public void setUp() {
        //driver = new ChromeDriver();
        driver = new FirefoxDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.get(URL);
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}
