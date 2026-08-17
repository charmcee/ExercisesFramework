package com.cheq.sauce_demo.runners;

import org.junit.runner.RunWith;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = {"src/test/resources/feature/"},
        glue = {"com.cheq.sauce_demo.stepdefinitions", "com/cheq/sauce_demo/hooks"},
        plugin = {"pretty", "html:target/cucumber-reports.html"},
        monochrome = true
        //tags = "@Register"
        //tags = "@Login and @Books"
        //tags = "@Login"
)
public class TestRunner {
}

