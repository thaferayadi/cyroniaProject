package com.e2eTest.automation.utils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;

public class Teardown {
	@After
	public void quitDriver(Scenario scenario) {
	    if (Setup.getDriver() != null) {
	        if (scenario.isFailed()) {
	            try {
	                final byte[] screenshot = ((TakesScreenshot) Setup.getDriver()).getScreenshotAs(OutputType.BYTES);
	                scenario.attach(screenshot, "image/png", "screenshot");
	            } catch (org.openqa.selenium.NoSuchWindowException e) {
	                System.out.println("Cannot take screenshot, window already closed");
	            }
	        }
	       Setup.getDriver().quit();
	        Setup.setDriver(null);
	    }
	}

}