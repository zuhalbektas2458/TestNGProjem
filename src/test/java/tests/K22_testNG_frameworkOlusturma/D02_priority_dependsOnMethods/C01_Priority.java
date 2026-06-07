package tests.K22_testNG_frameworkOlusturma.D02_priority_dependsOnMethods;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class C01_Priority {
    // uc farkli test method'u olusturun
    // testotomasyonu, wisequarter ve bestbuy sitelerine gidip
    // url'in testotomasyonu, wisequarter ve bestbuy kelimeleri icerdigini test edin
    // ve windowlari kapatin
    /*
        TestNG biz birsey soylemedi isek
        test method'larini alfabetik siraya uygun olarak calistirir

        1- biz test method'larina priority tanimlarsak
           priority degerlerini kucukten buyuge dogru calistirir

        2- bazi method'lar priority atayip, bazilarina atama yapmazsak
           atama yapilmayan method'larin priority degeri
           default deger olan 0 olur ve buna uygun sirada calisir

        3- ayni priority degerine sahip birden fazla method olursa
           esit priority degeri olanlar, kendi iclerinde alfabetik siraya uyarlar
     */

    WebDriver driver;


    @BeforeMethod
    public void setup(){

        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    }

    @AfterMethod

    public void teardown(){

        driver.quit();

    }


    @Test (priority = 1)

    public void testotomasyonuTest() throws InterruptedException {

        driver.get("https://www.testotomasyonu.com/");

        String expectedUrl="https://www.testotomasyonu.com/";

        String actualUrl=driver.getCurrentUrl();


        Assert.assertEquals(actualUrl,expectedUrl);
        Thread.sleep(1000);



    }


    @Test (priority = 2)

    public void wisequarterTest() throws InterruptedException {

        driver.get("https://wisequarter.com/");

        String expectedUrl="https://wisequarter.com/";

        String actualUrl=driver.getCurrentUrl();


        Assert.assertEquals(actualUrl,expectedUrl);

        Thread.sleep(1000);




    }

    @Test (priority = 3)

    public void bestbuyTest() throws InterruptedException {


        driver.get("https://www.bestbuy.com/");

        String expectedUrl="https://www.bestbuy.com/";

        String actualUrl=driver.getCurrentUrl();


        Assert.assertEquals(actualUrl,expectedUrl);
        Thread.sleep(1000);





    }



    }
