package tests.K27_CrossBrowserTestler;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.TestotomasyonuPage;
import utilities.ConfigReader;
import utilities.Driver;
import utilities.ReusableMethods;
import utilities.TestBaseCross;

public class C01_PositiveLoginTesti extends TestBaseCross{

    @Test
    public void positiveLoginTesti(){

        // 1- https://www.testotomasyonu.com/ anasayfasina gidin

        driver.get(ConfigReader.getProperty("toUrl"));
        ReusableMethods.bekle(1);

        // 2- account linkine basin
        driver.findElement(By.xpath("(//span[.='Account'])[1]"))
                .click();
        ReusableMethods.bekle(1);

        // 3-Kullanici email'i olarak gecerli email girin

        driver.findElement(By.xpath("//input[@id='email']"))
                .sendKeys(ConfigReader.getProperty("toGecerliMail"));
        ReusableMethods.bekle(1);


        // 4-  Kullanici sifresi olarak gecerli password girin

        driver.findElement(By.xpath("//input[@id='password']"))
                .sendKeys(ConfigReader.getProperty("toGecerliPassword"));
        ReusableMethods.bekle(1);


        // 5- Login butonuna basarak login olun

        driver.findElement(By.id("submitlogin"))
                .click();
        ReusableMethods.bekle(3);


        // 6- Basarili olarak giris yapilabildigini test edin

        Actions actions=new Actions(driver);

        actions.sendKeys(Keys.PAGE_DOWN).perform();


        WebElement logoutButonu = driver.findElement(By.xpath("//span[.='Logout']"));
        ReusableMethods.bekle(2);

        Assert.assertTrue(logoutButonu.isDisplayed());


     actions.scrollToElement(logoutButonu).perform();

        logoutButonu.click();

        ReusableMethods.bekle(1);

        // 7- logout olun


        driver.quit();



    }

}