import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;

public class ValidationText {

    WebDriver driver;
    SoftAssert softAssert;

    @BeforeMethod
    public void setup(){
        ChromeOptions options = new ChromeOptions();
        HashMap<String, Object> chromePrefs = new HashMap<>();
        chromePrefs.put("credentials_enable_service", false);
        chromePrefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", chromePrefs);
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("disable-infobars");

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        softAssert = new SoftAssert();
    }

    @Test
    public void validationTextTest(){
        //Переход на страницу
        driver.get("https://the-internet.herokuapp.com/typos");
        //Получаю список веб элементов
        List<WebElement> element = driver.findElements(By.tagName("p"));
        String firstLine = "This example demonstrates a typo being introduced. It does it randomly on each page load.";
        String secondLine = "Sometimes you'll see a typo, other times you won't.";
        for (int i = 1; i <= 10; i++) {
            softAssert.assertEquals(element.get(0).getText(), firstLine, "1 строка не совпадает с заданным эталоном " + i + " итерации");
            softAssert.assertEquals(element.get(1).getText(), secondLine, "2 строка не совпадает с заданным эталоном " + i + " итерации");
            driver.navigate().refresh();
            element = driver.findElements(By.tagName("p"));
        }
        softAssert.assertAll();
    }
    //*[@id="table1"]/tbody/tr[1]/td[1]   //*[@id="table1"]/tbody/tr[1]/td[2]
    ////*[@id="table1"]/tbody/tr[2]/td[1]
    @AfterMethod
    public void closeBrowser(){
        driver.quit();
    }

}
