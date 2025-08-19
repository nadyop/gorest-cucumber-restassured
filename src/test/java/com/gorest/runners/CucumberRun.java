package com.gorest.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com/gorest/steps"},
        plugin = {"pretty", "html:target/cucumber-report.html"},
        tags = "@Regression"
)
public class CucumberRun {
}