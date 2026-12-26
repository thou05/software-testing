package org.thou;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        searchGoogleV2();
    }

    public static void searchGoogleV2() throws InterruptedException {
        //1. Khai bao bien dai dien/tro den trinh duyet se duoc new
        WebDriver myBrowser;


        //2. Khai bao nguoi em song sinh, ga se dieu khien trinh duyet
        String driverPath = "chromedriver.exe";

        //3. new trinh duyet (mo trinh duyet) gan ket voi nguoi em song sinh
        System.setProperty("webdriver.chrome.driver", driverPath);

        ChromeOptions option = new ChromeOptions();
        option.addArguments("--incognito");
        option.addArguments("--lang=vi");
            //vi tieng viet
            //en-GB tieng anh
            //zh-cn: tieng hoa

        myBrowser = new ChromeDriver(option);

        //4. viet code dung selenium noi chuyen voi nguoi song sinh - driver

        myBrowser.get("https://www.google.com");
        //duyet trang tren object trinh duyet vua new

        myBrowser.manage().window().maximize();
        Thread.sleep(3000);  //app nghi 3s roi chay tiep lenh sau
        myBrowser.quit();
    }

    public static void searchGoogle(){
        //1. Khai bao bien dai dien/tro den trinh duyet se duoc new
        WebDriver myBrowser;
            //bien object thuoc bo thu vien Selenium
            //thang nay se tro den cai trinh duyet khi duoc new
            //moi lan new la 1 trinh duyet duoc mo ra, 1 vung ram duoc cap
            //1 object trinh duyet duoc new trong HEAP


        //2. Khai bao nguoi em song sinh, ga se dieu khien trinh duyet
        //no luon dc phat hanh song song voi phien ban trinh duyet ma ba tanh dung
        //tuong thich version voi trinh duyet dang dung !! BAT BUOC
        //WebDriver la ten goi cua nguoi ae song sinh, la file .exe/.dll
        String driverPath = "chromedriver.exe";


        //3. new trinh duyet (mo trinh duyet) gan ket voi nguoi em song sinh
        System.setProperty("webdriver.chrome.driver", driverPath);
            //giai thich: bao voi may ao java rang, co 1 thang .exe muon tham gia vao
            //danh sach class ma JVM quan ly
            //.exe .dll xa 1 dong class dieu khien trinh duyet vao trong JVM luc run-time
            //va goi nhom class nay la webdriver.chrome.driver -> hang so quy uoc san
            //code selenium qua class WebDriver, ChromeDriver se dung o duoi day
            //biet cach choi voi cac class cua .exe vua roi, vi chung dang o trong may ao

        myBrowser = new ChromeDriver();

        //4. viet code dung selenium noi chuyen voi nguoi song sinh - driver
        //driver biet cach noi chuyen voi trinh duyet that da new
        //trinh duyet san sang thong qua nguoi em dua het data (trang web trong ram)
        //cho minh duoi dang cay DOM - Document Object Model
        //trang HTML tra ve trong RAM cua trinh duyet duoc xem la 1 cay cac object
        //note/tag duoc xem la 1 object thuoc nhom WebElement

        myBrowser.get("https://www.google.com");
            //duyet trang tren object trinh duyet vua new

        myBrowser.manage().window().maximize();

        //ta se di tim cac tag, va hanh xu tren cac the
        //cac the nay la object, nam trong obj to la myBrowser (la field/dac tinh cua obj to)
        WebElement searchBox = myBrowser.findElement(By.name("q"));
            //lay dc o search duoi dang obj
        searchBox.sendKeys("selenium");
        searchBox.submit();
    }
}