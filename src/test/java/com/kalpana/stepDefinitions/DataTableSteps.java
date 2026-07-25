package com.kalpana.stepDefinitions;

import com.kalpana.pages.LoginPage;
import com.kalpana.utilities.TestContext;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.Map;

public class DataTableSteps {
    
    private final TestContext context;
    private final CommonSteps commonSteps;

    
    public DataTableSteps(TestContext context,CommonSteps commonSteps)
    {
        this.context=context;
        this.commonSteps=commonSteps;

    }


    @When("the user enters the following login details:")
    public void the_user_enters_the_following_login_details(DataTable dataTable) {

        Map<String,String> loginData=dataTable.asMap(String.class,String.class);

        commonSteps.lpage.enterEmailId(loginData.get("email"));
        commonSteps.lpage.enterPassword(loginData.get("password"));
    }


}
