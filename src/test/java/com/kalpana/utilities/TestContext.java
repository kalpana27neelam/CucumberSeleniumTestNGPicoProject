package com.kalpana.utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.concurrent.TimeUnit;

/*
One TestContext object is created per scenario — PicoContainer handles that automatically,
which is what makes this safe for parallel execution later (each scenario/thread gets its own isolated driver,
no shared static state).
 */
public class TestContext {

    public WebDriver driver;

    public TestContext()
    {
        System.out.println("PICO COntainer will call the constructor only one when creating the object for Hooks/steps .");
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
    }

    public void quitDriver()
    {
        if(driver!=null)
        {
            driver.quit();
        }
    }
}
