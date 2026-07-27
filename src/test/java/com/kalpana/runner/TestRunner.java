package com.kalpana.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features={"./src/test/resources/features"},
        glue={"com.kalpana.stepDefinitions","com.kalpana.hooks"},
        tags="@twofielddatatable",
        dryRun = false,
        monochrome = true,
        plugin = {"pretty","html:target/cucumber-reports.html"}
)
public class TestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel=true)
    public Object[][] scenarios()
    {
        return super.scenarios();
    }
}
