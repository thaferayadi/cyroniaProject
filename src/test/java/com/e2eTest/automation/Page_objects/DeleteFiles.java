package com.e2eTest.automation.Page_objects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class DeleteFiles {

    // زر سلة المهملات
    @FindBy(how = How.XPATH, using = "//p[normalize-space()='Corbeille']")
    private WebElement corbeilleBtn;

    @FindBy(how = How.XPATH, using = "(//button[@role='checkbox' and @value='on'])[1]")
    private WebElement areaCheckbox;

    @FindBy(how = How.XPATH, using = "//button[@role='checkbox' and @aria-checked='false']")
    private WebElement selectAllCheckbox;

    @FindBy(how = How.XPATH, using = "//p[normalize-space()='Supprimer définitivement']")
    private WebElement deleteInfinity;

    @FindBy(how = How.XPATH, using = "//button[normalize-space()='supprimer les éléments']")
    private WebElement deleteElement;

    @FindBy(how = How.XPATH, using = "//div[contains(text(),'deleted successfully')]")
    private WebElement succesDelete;

    public WebElement getCorbeilleBtn() {
        return corbeilleBtn;
    }

    public WebElement getAreaCheckbox() {
        return areaCheckbox;
    }

    public WebElement getSelectAllCheckbox() {
        return selectAllCheckbox;
    }

    public WebElement getDeleteInfinity() {
        return deleteInfinity;
    }

    public WebElement getDeleteElement() {
        return deleteElement;
    }

    public WebElement getSuccesDelete() {
        return succesDelete;
    }
}
