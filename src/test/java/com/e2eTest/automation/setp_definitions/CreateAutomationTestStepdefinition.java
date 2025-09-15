package com.e2eTest.automation.setp_definitions;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.e2eTest.automation.Page_objects.CreateAutomationTestPage;
import com.e2eTest.automation.utils.SelinumUtils;
import com.e2eTest.automation.utils.Setup;
import com.e2eTest.automation.utils.WaitUtils;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CreateAutomationTestStepdefinition {

    CreateAutomationTestPage createTest;
    WaitUtils waitutil;
    SelinumUtils selinum;

    public CreateAutomationTestStepdefinition() {
        createTest = new CreateAutomationTestPage();
        selinum=new SelinumUtils();
        waitutil = new WaitUtils();
    }

    @When("i pick the type of our testsorgznization")
    public void iPickTheTypeOfOurTestsorgznization() {
        WebElement TestOrganiz =waitutil.waitForElementToBeVisible(createTest.getDropdownCHoice(), 10);
        selinum.click(TestOrganiz);

    }
    
    @And("i click to the boutton se connecter to the dashboard")
    public void iClickToTheBouttonSeConnecterToTheDashboard() {
    	  WebElement selectdropdown =waitutil.waitForElementToBeVisible(createTest.getTymsyS25(), 10);
          selinum.click(selectdropdown);
          WebElement Btn =waitutil.waitForElementToBeVisible(createTest.getBtnSEconnecter(), 10);
          selinum.click(Btn);
    }
    @Then("i find in the dashboard the word {string}")
    public void iFindInTheDashboardTheWord(String expected) {
    	 WebElement TextBienvenue = waitutil.waitForElementToBeVisible(createTest.TextverificationBienvenue(), 10);
    	    String actualText = selinum.readText(TextBienvenue);
    	    Assertions.assertTrue(actualText.contains(expected), 
    	        "Expected text to contain: " + expected + " but was: " + actualText);
    }
    
    @And("i click to the session Project")
    public void iClickToTheSessionProject() {
    	 WebElement sessionProject =waitutil.waitForElementToBeVisible(createTest.clickSessionProject(), 10);
         selinum.click(sessionProject);
    }
    @And("i click to the button create automation")
    public void iClickToTheButtonCreateAutomation() {
     WebElement btnProject = waitutil.waitForElementToBeClickable(createTest.clickCreateProject(), 30);
     ((JavascriptExecutor) Setup.getDriver()).executeScript("arguments[0].scrollIntoView(true);", btnProject);
   ((JavascriptExecutor) Setup.getDriver()).executeScript("arguments[0].click();", btnProject);
   }
    
    @And("i add all the valid information of that popup")
    public void iAddAllTheValidInformationOfThatPopup() {
    	selinum.writeText(createTest.getName(),"bug");
    	selinum.click(createTest.getFirstDate());
    	selinum.click(createTest.getClickFirstDate());
    	selinum.click(createTest.getSecondDate());
    	selinum.click(createTest.getClickSecondDate());
        selinum.writeText(createTest.getDescriptionTextArea(),"We need to create best TestCases for the Client");
      	 WebElement Create =waitutil.waitForElementToBeClickable(createTest.getCreateAutomationProject(), 10);

        ((JavascriptExecutor) Setup.getDriver()).executeScript("arguments[0].click();",Create );

    }
    @Then("i should see the success message {string}")
    public void iShouldSeeTheSuccessMessage(String succes) {
    	WebElement actualtext = waitutil.waitForElementToBeVisible(createTest.getSuccessmessage(), 10);
	    String actualText = selinum.readText(actualtext);
	    Assertions.assertTrue(actualText.contains(succes), "Expected text to contain: " + succes + " but was: " + actualText);
    }
    @When("i click to the button online to see if the automation test")
    public void iClickToTheButtonOnlineToSeeIfTheAutomationTest() {
    	selinum.click(createTest.getBtnofRetour());
    }
    @Then("i should see the expected automationTest {string}")
    public void iShouldSeeTheExpectedAutomationTest(String succes) {
    	WebElement actualtext = waitutil.waitForElementToBeVisible(createTest.getFinalVerificationText(), 10);
	    String actualText = selinum.readText(actualtext);
	    Assertions.assertEquals(succes, actualText);
    }



}
