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

import java.time.Duration;
import java.util.HashMap;
import java.util.List;

public class Dropdown {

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
    public void dropDownTest(){
        //перешел на страницу
        driver.get("https://the-internet.herokuapp.com/dropdown");
        //
        Select select = new Select(driver.findElement(By.id("dropdown")));
        //получил список веб элементов
        List<WebElement> listWebElement = select.getOptions();
        //Вспомогательная опция для автоматизации процесса сравнения
        int chapterWebElement = 1;
        //в цикле идет жесткое сравнение текстовок
        for (int i = 1; i < listWebElement.size(); i++) {
            String actualOption = listWebElement.get(i).getText();
            String expectedOption = "Option " + chapterWebElement;
            Assert.assertEquals(actualOption, expectedOption, "Не совпадают текстовки из дропдауна");
            chapterWebElement++;
        }

        select.selectByIndex(1);
        Assert.assertEquals(select.getFirstSelectedOption(), "Option 1", "Опция под номером 1 не была выбрана");
        Assert.assertEquals(listWebElement.get(1).isSelected(), true, "Option 1 не помечен как выбранный");

        select.selectByIndex(2);
        Assert.assertEquals(select.getFirstSelectedOption(), "Option 2", "Опция под номером 2 не была выбрана");
        Assert.assertEquals(listWebElement.get(1).isSelected(), true, "Option 2 не помечен как выбранный");
    }

    @AfterMethod
    public void closeBrowser(){
        driver.quit();
    }

}
