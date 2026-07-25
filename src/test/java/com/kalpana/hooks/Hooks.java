package com.kalpana.hooks;

import com.kalpana.utilities.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks {

    private final TestContext context;

    //pico COntainer injects the same TestContext instance shared with step definitions
    public Hooks(TestContext context)
    {
        this.context=context;
    }

    @Before
    public void setUp(Scenario scenario)
    {
        System.out.println("The scenario name starting to execute is :"+scenario.getName());
    }


    @After
    public void tearDown(Scenario scenario)
    {
        if(scenario.isFailed())
        {
            byte[] screenshot=((TakesScreenshot)context.driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot,"image/png","Failure screenshot");
        }
        context.quitDriver();
    }
}
