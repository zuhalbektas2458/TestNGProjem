package tests.K22_testNG_frameworkOlusturma.D03_pageObjectModel_POM;

import org.testng.Assert;
import org.testng.annotations.Test;
import utilities.Driver;
import utilities.ReusableMethods;

public class C02_DriverClassKullanimi {

    // uc farkli test method'u olusturun
    // testotomasyonu, wisequarter ve bestbuy sitelerine gidip
    // url'in bu kelimeleri icerdigini test edin
    // ve windowlari kapatin

    @Test
    public void testotomasyonuTest() {

        Driver.getDriver().get("https://www.testotomasyonu.com/");

        String expectedUrlIcerik="https://www.testotomasyonu.com/";

        String actualUrlIcerik=Driver.getDriver().getCurrentUrl();


        Assert.assertTrue(actualUrlIcerik.contains(expectedUrlIcerik));
        ReusableMethods.bekle(1);
        Driver.quitDriver();


    }

    @Test
    public void wisequarterTest() {

        Driver.getDriver().get("https://wisequarter.com/");

        String expectedUrlIcerik="https://wisequarter.com/";

        String actualUrlIcerik=Driver.getDriver().getCurrentUrl();


        Assert.assertTrue(actualUrlIcerik.contains(expectedUrlIcerik));
        ReusableMethods.bekle(1);
        Driver.quitDriver();




    }

    @Test
    public void bestbuyTest() {


        Driver.getDriver().get("https://www.bestbuy.com/");

        String expectedUrlIcerik="https://www.bestbuy.com/";

        String actualUrlIcerik=Driver.getDriver().getCurrentUrl();


        Assert.assertTrue(actualUrlIcerik.contains(expectedUrlIcerik));
        ReusableMethods.bekle(1);
        Driver.quitDriver();



    }

}