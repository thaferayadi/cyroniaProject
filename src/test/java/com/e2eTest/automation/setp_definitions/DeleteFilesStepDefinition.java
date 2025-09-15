package com.e2eTest.automation.setp_definitions;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.e2eTest.automation.Page_objects.DeleteFiles;
import com.e2eTest.automation.utils.ConfigFileReader;
import com.e2eTest.automation.utils.SelinumUtils;
import com.e2eTest.automation.utils.WaitUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DeleteFilesStepDefinition {
    ConfigFileReader configFileReader;
    DeleteFiles deletefile;
    SelinumUtils selinumUtils;
    WaitUtils waitutil;

    public DeleteFilesStepDefinition() {
        configFileReader = new ConfigFileReader();
        deletefile = new DeleteFiles();
        selinumUtils = new SelinumUtils();
        waitutil = new WaitUtils();
    }

    @When("i click on the bouton Basket")
    public void iClickOnTheBoutonBasket() {
    	WebElement Basket = waitutil.waitForElementPresence(By.xpath("//p[normalize-space()='Corbeille']"), 15);
    	selinumUtils.click(Basket);

    }

    @And("i click to delete what i want of picture")
    public void iClickToDeleteWhatIWantOfPicture() {
    	   By checkboxLocator = By.xpath("//button[@type='button' and @role='checkbox' and @value='on']");

    	    WebElement checkbox = waitutil.waitForElementPresence(checkboxLocator, 20);

    	    selinumUtils.click(checkbox);
    }


    @And("i click on the boutton delete")
    public void iClickOnTheBouttonDelete() {
    	  By infinity = By.xpath("//p[normalize-space()='Supprimer définitivement']");
    	    WebElement DeleteInfinity = waitutil.waitForElementToBeClickable1(infinity, 20);
    	    selinumUtils.click(DeleteInfinity);

    	    By deleteElement = By.xpath("//button[normalize-space()='supprimer les éléments']");
    	    WebElement DeleteAll = waitutil.waitForElementToBeClickable1(deleteElement, 20);
    	    selinumUtils.click(DeleteAll);
        
    }

    @Then("i find a toast of succes {string}")
    public void iFindAToastOfSucces(String expectedText) {
        By toastLocator = By.xpath("//div[contains(text(),'" + expectedText + "')]");

        WebElement msg = waitutil.waitForElementToBeVisible1(toastLocator, 20);

        String actualText = selinumUtils.readText(msg);

        Assertions.assertTrue(actualText.contains(expectedText));

    }
}
