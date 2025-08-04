package base;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import pages.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.github.bonigarcia.wdm.webdriver.WebDriverBrowser;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import java.sql.Driver;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class BaseTest {
     protected WebDriver driver;
    public  LoginPage loginPage;
    @BeforeTest
    public void SetUp(){
        WebDriverManager.chromedriver().setup();

        Map<String, Object> prefs = new HashMap<String, Object>();

        prefs.put("profile.default_content_setting_values.notifications", 1);


        ChromeOptions options = new ChromeOptions();

        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--start-maximized");


        driver= new ChromeDriver(options);
        driver.get("https://dev-dash.janitri.in/");

        // The website shows an error asking to reload after enabling notifications.
        // This refresh might solve the issue by forcing the page to re-check the (now allowed) permission.
        driver.navigate().refresh();

        // Initialize the LoginPage object
        loginPage = new LoginPage(driver);
    }

    @AfterTest
    public void TearDown(){
       driver.quit();
    }
}
