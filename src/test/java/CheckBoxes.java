import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;

public class CheckBoxes {

    WebDriver driver;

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
    }

    @Test
    public void checkBox(){
        //перешел на страницу
        driver.get("https://the-internet.herokuapp.com/checkboxes");
        //получил список веб элементов(чекбоксов)
        List<WebElement> webElementList = driver.findElements(By.cssSelector("[type=checkbox]"));
        //активировал 1 чекбокс
        webElementList.get(0).click();
        //проверил что первый чекбокс действительно выбран
        Assert.assertEquals(webElementList.get(0).isSelected(), true);
        //проверил что второй чекбокс выбран
        Assert.assertEquals(webElementList.get(1).isSelected(), true);
        // сделал второй чекбокс unchecked
        webElementList.get(1).click();
        //проверил что второй чекбокс unchecked
        Assert.assertEquals(webElementList.get(1).isSelected(), false);

    }

    @AfterMethod
    public void closeBrowser(){
        driver.quit();
    }

}
