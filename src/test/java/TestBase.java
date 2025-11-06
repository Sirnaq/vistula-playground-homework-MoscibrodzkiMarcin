import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.PageFactory;
import pages.AddNewVersionPage;
import pages.KokpitPage;
import pages.LoginPage;
import pages.VersionsPage;

import java.util.concurrent.TimeUnit;

public class TestBase {
    WebDriver driver;
    LoginPage loginPage;
    KokpitPage kokpitPage;
    VersionsPage versionsPage;
    AddNewVersionPage addNewVersionPage;

    @Before
    public void setUp(){
        WebDriverManager.firefoxdriver().setup();

        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--headless");

        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        driver = new FirefoxDriver(options);

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);

        loginPage = PageFactory.initElements(driver, LoginPage.class);

        loginPage.open();
    }

    @After
    public void close() {
        if (driver != null) {
            driver.quit();
        }
    }
}
