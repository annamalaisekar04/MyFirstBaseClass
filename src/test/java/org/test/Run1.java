package org.test;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features="C:\\Users\\DELL\\Desktop\\TheFuturewall\\src\\test\\resources\\Feature\\DimensionalList.feature" , glue="org.stepdefine" , dryRun = false,monochrome = true)

public class Run1 {

}
