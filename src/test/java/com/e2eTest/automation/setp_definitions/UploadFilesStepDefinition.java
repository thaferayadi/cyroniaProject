package com.e2eTest.automation.setp_definitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.e2eTest.automation.Page_objects.UploadFiles;
import com.e2eTest.automation.utils.ConfigFileReader;
import com.e2eTest.automation.utils.SelinumUtils;
import com.e2eTest.automation.utils.WaitUtils;

import org.junit.jupiter.api.Assertions;


import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class UploadFilesStepDefinition {
	ConfigFileReader configFileReader;
	UploadFiles uploadfile;
	SelinumUtils selinumUtils;
	WaitUtils waitutil;

	public UploadFilesStepDefinition() {
		// Use lowercase to initialize the variables
		configFileReader = new ConfigFileReader();
		uploadfile = new UploadFiles();
		selinumUtils = new SelinumUtils();
		waitutil= new WaitUtils();
	}
	
	@When("i click to the session files")
	public void iClickToTheSessionFiles() {
	selinumUtils.click(uploadfile.clickFiles());
		}
	
	@And("i click to the boutton ajouter nouveau")
	public void iClickToTheBouttonAjouterNouveau() {
		WebElement AddImg=waitutil.waitForElementToBeClickable(uploadfile.clickAddFiles(), 15);
		selinumUtils.click(AddImg);
	}
	@And("i click to upload files")
	public void iClickToUploadFiles() {
		WebElement UploadClick=waitutil.waitForElementToBeClickable(uploadfile.clickUploadFiles(), 15);

		selinumUtils.click(UploadClick);

	}
	@And("i click to my device")
	public void iClickToMyDevice() {
		WebElement DeviceClick=waitutil.waitForElementToBeClickable(uploadfile.clickMydevice(), 15);

		selinumUtils.click(DeviceClick);
	}
	@And("i choose the files")
	public void iChooseTheFiles() {
		selinumUtils.uploadWithRobot("C:\\Users\\DELL\\Pictures\\tiger.jpg");
		WebElement ClickUploadOneFile=waitutil.waitForElementToBeClickable(uploadfile.clickUploadOneFile(), 15);
		selinumUtils.click(ClickUploadOneFile);

	}

	@Then("i should see the uploaded file {string}")
	public void iShouldSeeUploadedFile(String fileName) {
		  By uploadedFileXpath = By.xpath("//*[contains(normalize-space(.), '" + fileName + "')]");

		    WebElement uploadedFile = waitutil.waitForElementToBeVisible2(uploadedFileXpath, 10);

		    Assertions.assertTrue(uploadedFile.isDisplayed(), "File is not visible after upload");

	}

}
