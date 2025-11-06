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

public class TestBase {
    WebDriver driver;
    LoginPage loginPage;
    KokpitPage kokpitPage;
    VersionsPage versionsPage;
    AddNewVersionPage addNewVersionPage;

    @Before
    public void setUp(){
        System.setProperty("webdriver.gecko.driver", "C:\\bin\\geckodriver.exe");
        FirefoxOptions options = new FirefoxOptions();
        options.setCapability("marionette", true);
        options.setBinary("C:\\Program Files\\Mozilla Firefox\\firefox.exe");
        System.setProperty("webdriver.gecko.logfile", "C:\\temp\\geckodriver.log");
        driver = new FirefoxDriver(options);
        loginPage = PageFactory.initElements(driver, LoginPage.class);
        kokpitPage = PageFactory.initElements(driver, KokpitPage.class);
        versionsPage = PageFactory.initElements(driver, VersionsPage.class);
        addNewVersionPage = PageFactory.initElements(driver, AddNewVersionPage.class);
        loginPage.open();
    }

    @After
    public void close() {
        if (driver != null) {
            driver.quit();
        }
    }
}
