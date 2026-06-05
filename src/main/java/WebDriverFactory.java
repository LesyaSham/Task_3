import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class WebDriverFactory {

    public static WebDriver getWebDriver(String browserName) {
        if (browserName == null) {
            return createChromeDriver();
        }

        switch (browserName.toLowerCase()) {
            case "yandex":
                return createYandexDriver();
            case "chrome":
            default:
                return createChromeDriver();
        }
    }

    private static WebDriver createChromeDriver() {
        WebDriverManager.chromedriver().setup();
        return new ChromeDriver();
    }

    private static WebDriver createYandexDriver() {
        WebDriverManager.chromedriver().browserVersion("146").setup();
        ChromeOptions options = new ChromeOptions();

        String userProfile = System.getenv("USERPROFILE");
        options.setBinary(userProfile + "\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe");

        return new ChromeDriver(options);
    }
}
