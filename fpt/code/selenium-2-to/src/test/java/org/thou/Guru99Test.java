package org.thou;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

class Guru99Test {
    private static WebDriver myBrowser;
    private static String driverPath = "chromedriver.exe";

    @BeforeEach
    void setUp() {
        //chuan bi value cho cac bien, khoi dong trinh duyet
        System.setProperty("webdriver.chrome.driver", driverPath);
        myBrowser = new ChromeDriver();

        myBrowser.manage().window().maximize();
    }

    @Test
    void testLoginGivenRightAccountSaysHelloUserName() throws InterruptedException {
        String username = "mngr632171";
        String pass = "UtEganU";

        myBrowser.get("https://www.demo.guru99.com/V4/");

        //tim the username va password qua: css selector, jquery, xpath, name, id, class...
        //chinh la 1 dang cau query/sql ap dung cho tim data the phia sau trinh duyet
        //xpath, css selector ~~ sql
        //trang web, browser ~~ csdl

        //dua cau query xpath cho myBrowser, tim the gium giong F12, ctrl F
        //neu tim thay the, thi do la 1 obj dc tra ve, thuoc class webelement
        WebElement usernameTag = myBrowser.findElement(By.xpath("(//input[@name='uid'])[1]"));
        usernameTag.sendKeys(username);  //go vao text neu tim thay the/tag

        WebElement passTag = myBrowser.findElement(By.cssSelector("input[name='password']"));
        passTag.sendKeys(pass);

        WebElement loginTag = myBrowser.findElement(By.xpath("(//input[@name='btnLogin'])[1]"));
        loginTag.click();

        Thread.sleep(5000);
            //can phai cho chuyen trang xong
            //do mang, do ki thuat front-end nhanh hay cham khi render ra trang web moi
            //ep code minh cho/wait de dong bo toc do render ra trang moi
            //tim ngay tag o trang moi 99% exception
            //do tim the moi o trang cu, trang moi chua kip render
        //WAIT KHI CHUYEN TRANG

        WebElement helloTag = myBrowser.findElement(By.xpath("/html/body/table/tbody/tr/td/table/tbody/tr[3]/td"));
        String actualHelloMsg = helloTag.getText();

        assertEquals("Manger Id : " + username, actualHelloMsg);

    }


    @AfterEach
    void tearDown() {
        myBrowser.quit();
            //don dep rac, undo khi @Test da chay, da lam thay doi hien trang nao do
            //vd: DB co rac do chay test CRUD
    }
}