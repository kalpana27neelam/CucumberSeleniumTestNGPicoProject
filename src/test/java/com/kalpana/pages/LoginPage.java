package com.kalpana.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public LoginPage(WebDriver ldriver)
    {
        this.driver=ldriver;
        this.wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver,this);
    }

    @FindBy(id="Email")
    WebElement emailId;

    @FindBy(name="Password")
    WebElement password;

    @FindBy(xpath="//button[contains(text(),'Log in')]")
    WebElement loginbutton;

    @FindBy(css = ".message-error.validation-summary-errors")
    WebElement errorMessage;

    public void goToUrl(String url)
    {
        driver.get(url);
    }

    public void enterEmailId(String email)
    {
        wait.until(ExpectedConditions.visibilityOf(emailId));
        emailId.clear();
        emailId.sendKeys(email);
    }

    public void enterPassword(String pwd)
    {
        wait.until(ExpectedConditions.visibilityOf(password));
        password.clear();
        password.sendKeys(pwd);
    }

    public void clickLoginButton()
    {
        wait.until(ExpectedConditions.elementToBeClickable(loginbutton));
        loginbutton.click();
    }

    public boolean isErrorDisplayed()
    {
        try
        {
            System.out.println("Error message is dispalyed:");
            return errorMessage.isDisplayed();
        }catch(Exception e)
        {
            return false;
        }
    }

    public String getCurrentUrl()
    {
        return driver.getCurrentUrl();
    }
}
