import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;

public class WorkWithElements {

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
    public void addedAndRemoveTest(){
        // переход на страницу
        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");

        // двойное нажатие на кнопку "Add Element"
        driver.findElement(By.xpath("//*[@id=\"content\"]/div/button")).click();
        driver.findElement(By.xpath("//*[@id=\"content\"]/div/button")).click();

        //Добавление в список элементов по имени класса
        List<WebElement> list = driver.findElements(By.className("added-manually"));

        //Удаление добавленного элемента - должен остаться только один элемент Delete
        list.get(0).click();

        //получение списка неудаленных элементов
        list = driver.findElements(By.className("added-manually"));

        //использую такой ассерт, тк тут нет множественного сравнения, если бы было множественное наследование, то использовал бы SoftAssert
        Assert.assertEquals(list.size(), 1);
    }

    @AfterMethod
    public void closeBrowser(){
        //driver.quit();
    }
}
