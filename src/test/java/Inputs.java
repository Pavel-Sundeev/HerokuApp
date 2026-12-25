import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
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

public class Inputs {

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
    public void inputWordTest(){
        //переход на страницу
        driver.get("https://the-internet.herokuapp.com/inputs");
        //поиск элемента и попытка вставки в него текста
        String inputWords = "Проверка текста";
        driver.findElement(By.tagName("input")).sendKeys(inputWords);
        //Получение актуальных данных с тэга input
        Assert.assertEquals(driver.findElement(By.tagName("input")).getDomProperty("value"), "", "В тэг input был введен текст");
        //Проверка что будет при нажатии кнопок Arrow_up/Arrow_down
        driver.findElement(By.tagName("input")).sendKeys(Keys.ARROW_UP);
        Assert.assertEquals(driver.findElement(By.tagName("input")).getDomProperty("value"), "1", "Не было получено числовое значение");
    }

    @Test
    public void inputNumberTest(){
        //переход на страницу
        driver.get("https://the-internet.herokuapp.com/inputs");
        String number = "123";
        driver.findElement(By.tagName("input")).sendKeys(number);
        //Убеждаемся что цифры были действительно введены
        Assert.assertEquals(driver.findElement(By.tagName("input")).getDomProperty("value"), number, "Цифры не были введены в поле input");
        //Увеличиваем цифровое значение на 2 единицы через Keys.ARROW_UP
        driver.findElement(By.tagName("input")).sendKeys(Keys.ARROW_UP);
        driver.findElement(By.tagName("input")).sendKeys(Keys.ARROW_UP);
        //Убеждаемся, что цифровое значение в поле было увеличено на 2 единицы
        Assert.assertEquals(driver.findElement(By.tagName("input")).getDomProperty("value"), "125", "Значение не было увеличено на 2");
        //Уменьшаем данное значение на 1
        driver.findElement(By.tagName("input")).sendKeys(Keys.ARROW_DOWN);
        //Убеждаемся что значение уменьшено на 1
        Assert.assertEquals(driver.findElement(By.tagName("input")).getDomProperty("value"), "124", "Значение не было уменьшено на 1");
    }

    @AfterMethod
    public void closeBrowser(){
        driver.quit();
    }

}
