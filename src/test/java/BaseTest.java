import io.restassured.RestAssured;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;

    @BeforeEach
    public void globalUiSetUp() {
        RestAssured.baseURI = "https://qa-stellarburgers.education-services.ru";

        String browserName = System.getProperty("browser");
        driver = WebDriverFactory.getWebDriver(browserName);

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @AfterEach
    public void globalUiTearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}