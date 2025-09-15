package com.e2eTest.automation.Page_objects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import com.e2eTest.automation.utils.BasePage;
import com.e2eTest.automation.utils.Setup;

public class UploadFiles extends BasePage {
    @FindBy(how = How.XPATH, using = "//span[normalize-space(.)='Fichiers']")
    private   WebElement fichier;
    
    @FindBy(how = How.XPATH, using = "//button[contains(normalize-space(.), 'Ajouter nouveau')]") 
    private  WebElement AjouterNouveau;

    @FindBy(how = How.XPATH, using = "//p[normalize-space()='Télécharger un fichier']")
    public static   WebElement UploadFILES;
    
    @FindBy(how = How.XPATH, using = "//div[contains(text(),'My Device')]") 
    private  WebElement MyDevice;
    @FindBy(how = How.XPATH, using = "//button[contains(normalize-space(.), 'Upload 1 file')]") 
    private  WebElement UploadOneFile;
       // Constructor
    public UploadFiles() {
        super(Setup.getDriver());
    }

    // Getter methods
    public  WebElement clickFiles() {
        return fichier;
    }

    public  WebElement clickAddFiles() {
        return AjouterNouveau;
    }
    public  WebElement clickUploadFiles() {
        return UploadFILES;
    }
    public  WebElement clickMydevice() {
        return MyDevice;
    }
    public  WebElement clickUploadOneFile() {
        return UploadOneFile;
    }
}
