package com.kalpana.stepDefinitions;

import com.kalpana.pages.LoginPage;
import com.kalpana.utilities.ConfigReader;
import com.kalpana.utilities.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class CommonSteps {

    private final TestContext context;

    public LoginPage lpage;

    public CommonSteps(TestContext context)
    {
        this.context=context;
    }

    @Given("the user is on the nopCommerce admin login page")
    public void the_user_is_on_the_nop_commerce_admin_login_page() {
        lpage=new LoginPage(context.driver);
        lpage.goToUrl(ConfigReader.getPropertyValue("baseUrl"));
    }
    @When("the user clicks the login button")
    public void the_user_clicks_the_login_button() {
        lpage.clickLoginButton();
    }
    @Then("the result should be {string}")
    public void the_result_should_be(String result) {

        if(result.equals("success"))
        {
            Assert.assertTrue(lpage.getCurrentUrl().contains("/admin"),"Expected admin Dashboard Url but got :"+ lpage.getCurrentUrl());
        }
        else
        {
            Assert.assertTrue(lpage.isErrorDisplayed(),"Expected error message but not shown");
        }
    }
}
