import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.HashMap;

public class WorkWithActions {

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
    public void hoversTest(){
        driver.get("https://the-internet.herokuapp.com/hovers");
        Actions action = new Actions(driver);
        //путь к карточке пользователя
        WebElement element = driver.findElement(By.xpath("//*[@id=\"content\"]/div/div[1]"));
        //путь к кнопке View profile
        WebElement profile = driver.findElement(By.xpath("//*[@id=\"content\"]/div/div[1]/div/a"));
        //частично собираю цепочку
        action
                .moveToElement(element)
                .perform();
        //имя пользователя
        WebElement userName = driver.findElement(By.xpath("//*[@id=\"content\"]/div/div[1]/div/h5"));
        //сравниваю имя пользователя с карточки и заданное значение
        Assert.assertEquals(userName.getText(), "name: user1", "Проверка имени под карточкой профиля прошло неуспешно");
        action
                .moveToElement(profile)
                .click()
                .build()
                .perform();
        String error = driver.findElement(By.xpath("/html/body/h1")).getText();
        Assert.assertEquals(error, "Not Found", "Сравнение с текстовкой ошибки 'Not Found' неуспешно");

    }

    @AfterMethod
    public void closeBrowser(){
        driver.quit();
    }

}
