
package tests.K22_testNG_frameworkOlusturma.D06_DriverClassiDinamikYapma;

import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.TestotomasyonuPage;
import utilities.ConfigReader;
import utilities.Driver;
import utilities.ReusableMethods;


public class C01_AlisverisTesti {

    @Test(groups = "E2E")
    public void alisverisTesti(){

        //1- https://www.testotomasyonu.com/ anasayfasina gidin
        Driver.getDriver().get(ConfigReader.getProperty("toUrl"));

        TestotomasyonuPage testotomasyonuPage=new TestotomasyonuPage();


        //2- belirlenmis arama kelimesi icin arama yapin
        testotomasyonuPage.aramaKutusu.sendKeys(ConfigReader.getProperty("toAranacakKelime") +Keys.ENTER);


        //3- Listelenen sonuclardan ilkini tiklayin

        ReusableMethods.bekle(2);

        testotomasyonuPage.bulunanUrunElementleriList.get(0).click();



        //4- urun ismini kaydedin ve urunu sepete ekleyin

        String IlkUrunIsmi=testotomasyonuPage.ilkUrunSayfasindakiIsimElementi.getText();

        Actions actions=new Actions(Driver.getDriver());

        actions.sendKeys(Keys.PAGE_DOWN).perform();
        ReusableMethods.bekle(2);

        testotomasyonuPage.addToCartButonu.click();




        //5- your cart linkine tiklayin

        actions.sendKeys(Keys.PAGE_UP).perform();
        actions.sendKeys(Keys.PAGE_UP).perform();

        ReusableMethods.bekle(3);

        testotomasyonuPage.yourCartElementi.click();


        //6- kaydettiginiz urun ismi ile sepetteki urun isminin ayni oldugunu test edin
        ReusableMethods.bekle(2);

        String sepettekiUrunIsmi=testotomasyonuPage.sepettekiUrunIsimElementi.getText();

        Assert.assertEquals(sepettekiUrunIsmi,IlkUrunIsmi);


        //7- sayfayi kapatin

        Driver.quitDriver();



    }
}
