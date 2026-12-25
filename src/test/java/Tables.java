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
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;

public class Tables {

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
    public void Test(){
        driver.get("https://the-internet.herokuapp.com/tables");

        // Ячейка 1: первая строка данных, первая колонка (Last Name) → "Smith"
        String lastName = driver.findElement(
                By.xpath("//*[@id=\"table1\"]/tbody/tr[1]/td[1]")).getText();

        // Ячейка 2: первая строка, третья колонка (Email) → "jsmith@gmail.com"
        String email = driver.findElement(
                By.xpath("//*[@id=\"table1\"]/tbody/tr[1]/td[3]")).getText();

        // Ячейка 3: вторая строка, вторая колонка (First Name) → "Frank"
        String firstName2 = driver.findElement(
                By.xpath("//*[@id=\"table1\"]/tbody/tr[2]/td[2]")).getText();

        // Ячейка 4: третья строка, четвёртая колонка (Due) → "$100.00"
        String due3 = driver.findElement(
                By.xpath("//*[@id=\"table1\"]/tbody/tr[3]/td[4]")).getText();

        // Ячейка 5: четвёртая строка, шестая колонка (Action) → "edit delete"
        String action4 = driver.findElement(
                By.xpath("//*[@id=\"table1\"]/tbody/tr[3]/td[6]")).getText();

        softAssert.assertEquals(lastName, "Smith", "Last Name в строке 2");
        softAssert.assertEquals(email, "jsmith@gmail.com", "Email в строке 2");
        softAssert.assertEquals(firstName2, "Frank", "First Name в строке 3");
        softAssert.assertEquals(due3, "$100.00", "Due в строке 4");
        softAssert.assertEquals(action4, "edit delete", "Action в строке 5");

        softAssert.assertAll();
    }

    @AfterMethod
    public void closeBrowser(){
        driver.quit();
    }

}
