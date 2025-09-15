package com.e2eTest.automation.setp_definitions;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.e2eTest.automation.Page_objects.CreateInvalidAutomation;
import com.e2eTest.automation.utils.SelinumUtils;
import com.e2eTest.automation.utils.Setup;
import com.e2eTest.automation.utils.WaitUtils;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CreateInvalidAutomationStepDefinition {
    CreateInvalidAutomation createTest; 
    WaitUtils waitutil;
    SelinumUtils selinum;

    public CreateInvalidAutomationStepDefinition() {
        createTest = new CreateInvalidAutomation();
        selinum = new SelinumUtils();
        waitutil = new WaitUtils();
    }

    @When("i choose the type of our testsorgznization")
    public void iChooseTheTypeOfOurTestsorgznization() {
        WebElement TestOrganiz = waitutil.waitForElementToBeVisible(createTest.getDropdownCHoice(), 10);
        selinum.click(TestOrganiz);
    }

    @And("i click on the boutton seconnecter")
    public void iClickOnTheBouttonSeconnecter() {
        WebElement selectdropdown = waitutil.waitForElementToBeVisible(createTest.getTymsyS25(), 10);
        selinum.click(selectdropdown);
        WebElement Btn = waitutil.waitForElementToBeVisible(createTest.getBtnSEconnecter(), 10);
        selinum.click(Btn);
    }

    @And("i will find on the dashboard the word {string}")
    public void iWillFindOnTheDashboardTheWord(String expected) {
        WebElement TextBienvenue = waitutil.waitForElementToBeVisible(createTest.TextverificationBienvenue(), 10);
        String actualText = selinum.readText(TextBienvenue);
        Assertions.assertTrue(actualText.contains(expected),
            "Expected text to contain: " + expected + " but was: " + actualText);
    }

    @When("i click on the Project")
    public void iClickOnTheProject() {
        WebElement sessionProject = waitutil.waitForElementToBeVisible(createTest.clickSessionProject(), 10);
        selinum.click(sessionProject);
    }

    @And("i click on button createautomation")
    public void iClickOnButtonCreateautomation() {
        WebElement btnProject = waitutil.waitForElementToBeClickable(createTest.clickCreateProject(), 30);
        ((JavascriptExecutor) Setup.getDriver()).executeScript("arguments[0].scrollIntoView(true);", btnProject);
        ((JavascriptExecutor) Setup.getDriver()).executeScript("arguments[0].click();", btnProject);
    }

    @And("i write the name {string}")
    public void iWriteTheName(String string) {
        selinum.writeText(createTest.getName(), string);
    }

    @And("i create all the information")
    public void iCreateAllTheInformation() {
    	try {
            // انتظار تاريخ البداية قبل النقر
            WebElement firstDate = waitutil.waitForElementToBeVisible1(By.xpath("//p[normalize-space()='Sélectionnez la date de début du projet']"), 10);
            selinum.click(firstDate);

            WebElement clickFirstDate = waitutil.waitForElementToBeVisible1(By.xpath("//button[@name='day' and contains(@class,'rdp-button') and normalize-space(text())='2']"), 10);
            selinum.click(clickFirstDate);

            WebElement secondDate = waitutil.waitForElementToBeVisible1(By.xpath("//p[normalize-space()='Sélectionnez la date de fin du projet']"), 10);
            selinum.click(secondDate);

            WebElement clickSecondDate = waitutil.waitForElementToBeVisible1(By.xpath("//button[normalize-space()='13']"), 10);
            selinum.click(clickSecondDate);

            WebElement descArea = waitutil.waitForElementToBeVisible(createTest.getDescriptionTextArea(), 10);
            selinum.writeText(descArea, "We need to create best TestCases for the Client");

            WebElement createBtn = waitutil.waitForElementToBeClickable(createTest.getCreateAutomationProject(), 10);
            ((JavascriptExecutor) Setup.getDriver()).executeScript("arguments[0].click();", createBtn);

        } catch (org.openqa.selenium.StaleElementReferenceException | org.openqa.selenium.NoSuchElementException e) {
            iCreateAllTheInformation();
        }
    }

    @Then("i need to see the error message {string}")
    public void iNeedToSeeTheSuccessMessage(String expectedMessage) {
    	 String actualText = "";
    	    try {
    	        if (expectedMessage.equals("Nom est requis")) {
    	            actualText = selinum.readText(createTest.getNameRequiredMessage());
    	        } else {
    	            WebElement messageElement = createTest.getToastMessage("Un projet");
    	            actualText = selinum.readText(messageElement);
    	        }
    	    } catch (org.openqa.selenium.StaleElementReferenceException e) {
    	        if (expectedMessage.equals("Nom est requis")) {
    	            actualText = selinum.readText(createTest.getNameRequiredMessage());
    	        } else {
    	            WebElement messageElement = createTest.getToastMessage("Un projet");
    	            actualText = selinum.readText(messageElement);
    	        }
    	    }

    	    Assertions.assertTrue(actualText.contains(expectedMessage),
    	        "Expected message: " + expectedMessage + " but got: " + actualText);
}
}