package com.kalpana.stepDefinitions;

import com.kalpana.pages.LoginPage;
import com.kalpana.utilities.ConfigReader;
import com.kalpana.utilities.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LoginStepDefinitions {

    private final TestContext context;
    private final CommonSteps commomsteps;

    public LoginStepDefinitions(TestContext context,CommonSteps commomsteps)
    {
        this.context=context;
        this.commomsteps=commomsteps;
    }


    @When("the user enters email {string} and password {string}")
    public void the_user_enters_email_and_password(String email, String password) {

       commomsteps.lpage.enterEmailId(email);
       commomsteps.lpage.enterPassword(password);

    }

}
