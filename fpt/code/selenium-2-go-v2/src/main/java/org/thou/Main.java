package org.thou;

import org.openqa.selenium.WebDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        WebDriver browser;

        WebDriverManager.chromedriver().setup();
        //tu kiem tra version trinh duyet, tu di download .exe tuong ung
        //tu khai bao voi JVM ve driver  ~~ System.setProperty(..)

        //viec con lai cua minh la new browser, va dieu khien
        browser = new ChromeDriver();
        browser.manage().window().maximize();
        Thread.sleep(5000);
        browser.quit();
    }
}