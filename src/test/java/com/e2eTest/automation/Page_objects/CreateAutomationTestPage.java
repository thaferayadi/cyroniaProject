package com.e2eTest.automation.Page_objects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import com.e2eTest.automation.utils.BasePage;
import com.e2eTest.automation.utils.Setup;

public class CreateAutomationTestPage extends BasePage {
    @FindBy(how = How.XPATH, using = "//p[normalize-space()='Sélectionnez votre organisation']")
      private   WebElement Dropdownchoice;
    
    @FindBy(how = How.XPATH, using = "//p[normalize-space(text())='THYMSYS25']") 
    private  WebElement TymsyS25;

    @FindBy(how = How.XPATH, using = "//button[normalize-space()='Se connecter']")
    private   WebElement btnSeconnecter;
    
    @FindBy(how = How.XPATH, using = "//p[starts-with(normalize-space(), 'Bienvenue')]") 
    private  WebElement TextVerification;
    
    @FindBy(how = How.XPATH, using = "//button[.//span[normalize-space()='Projets']]")

    private  WebElement ProjectBtn;
    
    @FindBy(how = How.XPATH, using = "//button[contains(., 'Créer projet')]")
    private WebElement BtnCreateProject;
    
    @FindBy(how = How.XPATH, using = "//input[@id='name']")
    private   WebElement Name;
	@FindBy(how = How.XPATH, using = "//p[normalize-space()='Sélectionnez la date de début du projet']")
    private   WebElement DateFirst;
	
	@FindBy(how = How.XPATH, using = "//button[@name=\"day\" and contains(@class, \"rdp-button\") and normalize-space(text())=\"2\"]")
    private   WebElement ClickDateFirst;
	
	@FindBy(how = How.XPATH, using = "//p[normalize-space()='Sélectionnez la date de fin du projet']")
    private   WebElement DateFinal;
	
	@FindBy(how = How.XPATH, using = "//button[normalize-space()='13']")
    private   WebElement ClickDateFinal;
	
	@FindBy(how = How.XPATH, using = "//textarea[@id='description']")
    private   WebElement DescriptionTextArea;
	@FindBy(how = How.XPATH, using = "//button[contains(@class,'font-semibold') and normalize-space()='Créer le projet']")
    private   WebElement createTheAutomationTest;
   
	@FindBy(how = How.XPATH, using = "//div[contains(.,'Projet créé avec succès')]")
    private   WebElement Successmessage;
	
	@FindBy(how = How.XPATH, using = "//button[contains(@class,'inline-flex') and contains(@class,'rounded-[8px]')]")
    private   WebElement BtnOfRetour;
	
	@FindBy(how = How.XPATH, using = "//h2[normalize-space()='bug']")
    private   WebElement FinalVerificationText;
       // Constructor
    public CreateAutomationTestPage() {
        super(Setup.getDriver());
    }

    // Getter methods
    public  WebElement getDropdownCHoice() {
        return Dropdownchoice;
    }
    
   
    public  WebElement getTymsyS25() {
        return TymsyS25;
    }
    
    public   WebElement getBtnSEconnecter() {
        return btnSeconnecter;
    }
    
    public   WebElement TextverificationBienvenue() {
        return TextVerification;
    }
  
    public   WebElement clickSessionProject() {
        return ProjectBtn;
    }
    public   WebElement clickCreateProject() {
        return BtnCreateProject;
    }
    
    public WebElement getName() {
        return Name;
    }
    public WebElement getFirstDate() {
        return DateFirst;
    }
    public WebElement getClickFirstDate() {
        return ClickDateFirst;
    }
    public WebElement getSecondDate() {
        return DateFinal;
    }
    public WebElement getClickSecondDate() {
        return ClickDateFinal;
    }
    public WebElement getDescriptionTextArea() {
        return DescriptionTextArea;
    }
    public WebElement getCreateAutomationProject() {
        return createTheAutomationTest;
    }
    public WebElement getSuccessmessage() {
        return Successmessage;
    }
    public WebElement getBtnofRetour() {
        return BtnOfRetour;
    }
    public WebElement getFinalVerificationText() {
        return FinalVerificationText;
    }
    
}
