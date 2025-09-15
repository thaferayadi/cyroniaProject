package com.e2eTest.automation.setp_definitions;

import com.e2eTest.automation.Page_objects.LoginPage;
import com.e2eTest.automation.utils.ConfigFileReader;
import com.e2eTest.automation.utils.SelinumUtils;
import com.e2eTest.automation.utils.Setup;
import com.e2eTest.automation.utils.WaitUtils;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebElement;

public class LoginStepDefinition {

	// Use lowercase for instance variables
	ConfigFileReader configFileReader;
	LoginPage loginPage;
	SelinumUtils selinumUtils;
	WaitUtils waitutil;

	public LoginStepDefinition() {
		// Use lowercase to initialize the variables
		configFileReader = new ConfigFileReader();
		loginPage = new LoginPage();
		selinumUtils = new SelinumUtils();
		waitutil= new WaitUtils();
	}
	@Given("I am on the login page")
	public void iAmOnTheLoginPage() {
	          Setup.getDriver().get(configFileReader.getProperty("home.url"));

	}
	@When("I enter username {string}")
	public void iEnterUsername(String username) {
	 WebElement emailField = waitutil.waitForElementToBeVisible(loginPage.getUsername(), 30);
	 selinumUtils.writeText(emailField , username);
	}
	@And("I enter password {string}")
	public void iEnterPassword(String password) {
		WebElement passwordField = waitutil.waitForElementToBeVisible(loginPage.getPassword(),20);
		 selinumUtils.writeText(passwordField , password); 
	}
	@And("I click the login button")
	public void iClickTheLoginButton() {
		WebElement Btn = waitutil.waitForElementToBeVisible(loginPage.getLoginButton(),20);
    	selinumUtils.click(Btn); 
    	

	}
	@Then("I should see {string}")
	public void iShouldSee(String expectedText) {
	    WebElement message;

	    switch (expectedText) {
	        case "ahmed ayadi":
	            message = waitutil.waitForElementToBeVisible(loginPage.getDashboardTitle(), 30);
	            break;
	        case "Identifiants utilisateur invalides.":
	            message = waitutil.waitForToastMessage(loginPage.getToastMessage(expectedText), 30);
	            break;
	        case "L'e-mail est requis":
	            message = waitutil.waitForElementToBeVisible(loginPage.getFieldErrorMessage(), 30);
	            break;
	        case "Le mot de passe est requis":
	            message = waitutil.waitForElementToBeVisible(loginPage.getPasswordRequiredError(), 30);
	            break;
	        case "Email invalide":
	            WebElement emailField = loginPage.getUsername(); 

	            Boolean isValid = (Boolean) ((org.openqa.selenium.JavascriptExecutor) Setup.getDriver())
	                    .executeScript("return arguments[0].checkValidity();", emailField);

	            String validationMessage = (String) ((org.openqa.selenium.JavascriptExecutor) Setup.getDriver())
	                    .executeScript("return arguments[0].validationMessage;", emailField);

	            Assertions.assertFalse(isValid, "Expected email to be invalid but it was valid!");

	            Assertions.assertTrue(validationMessage != null && !validationMessage.isEmpty(),
	                    "Expected a browser validation message but got empty.");

	            System.out.println("⚠️ Browser validation message: " + validationMessage);

	            return;
	        default:
	            throw new RuntimeException("No matching element for: " + expectedText);
	    }

	    Assertions.assertTrue(
	        selinumUtils.readText(message).contains(expectedText) || 
	        (expectedText.equals("Il est temps de choisir") && selinumUtils.readText(message).startsWith("Il est temps de choisir")),
	        "Expected text to contain: " + expectedText + " but found: " + selinumUtils.readText(message)
	    );
	}
	
}