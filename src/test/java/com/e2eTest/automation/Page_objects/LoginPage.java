package com.e2eTest.automation.Page_objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import com.e2eTest.automation.utils.BasePage;
import com.e2eTest.automation.utils.Setup;

public class LoginPage extends BasePage {

    // Retrieve elements - Removed static
    @FindBy(how = How.ID, using = "email")
    private   WebElement Email;
    
    @FindBy(how = How.ID, using = "password") 
    private  WebElement password;

    @FindBy(how = How.XPATH, using = "//button[@type='submit']")
    public static   WebElement btnLogin;
    
    @FindBy(how = How.XPATH, using = "//h2[contains(normalize-space(.),'ahmed ayadi')]") 
    private  WebElement TextVerification;
    
    @FindBy(how = How.XPATH, using = "//p[text()=\"L'e-mail est requis\"]")

    private  WebElement errormessageforemail;
    
    @FindBy(how = How.XPATH, using = "//p[contains(text(),'Le mot de passe est requis')]")
    private WebElement passwordRequiredError;
	@FindBy(how = How.XPATH, using = "//p[normalize-space()='Se connecter avec Google']")
    private   WebElement BtnGmailCompte;
    
   
       // Constructor
    public LoginPage() {
        super(Setup.getDriver());
    }

    // Getter methods
    public  WebElement getUsername() {
        return Email;
    }

    public  WebElement getPassword() {
        return password;
    }
    
    public  WebElement getLoginButton() {
        return btnLogin;
    }
    
    public   WebElement getDashboardTitle() {
        return TextVerification;
    }
    
    public By getToastMessage(String messageText) {
        return By.xpath("//div[contains(@class,'toast') and contains(.,'" + messageText + "')]");
    }
  
    public   WebElement getFieldErrorMessage() {
        return errormessageforemail;
    }
    public WebElement getPasswordRequiredError() {
        return passwordRequiredError;
    }
     
    
}
