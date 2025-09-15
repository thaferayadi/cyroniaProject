package com.e2eTest.automation.utils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.function.Function;
import org.openqa.selenium.StaleElementReferenceException;

public class WaitUtils {

	private WebDriver driver;

	public WaitUtils() {
	    this.driver = Setup.getDriver();
	}

	public WebElement waitForElementToBeVisible(WebElement element, int timeoutInSeconds) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
		return wait.until(ExpectedConditions.visibilityOf(element));
	}
	public WebElement waitForElementClickable(WebDriver driver, By locator, int timeoutSeconds, int pollingMillis) {
	    FluentWait<WebDriver> wait = new FluentWait<>(driver)
	            .withTimeout(Duration.ofSeconds(timeoutSeconds))
	            .pollingEvery(Duration.ofMillis(pollingMillis))
	            .ignoring(NoSuchElementException.class);

	    WebElement element = wait.until(new Function<WebDriver, WebElement>() {
	        public WebElement apply(WebDriver driver) {
	            WebElement el = driver.findElement(locator);
	            if(el.isDisplayed() && el.isEnabled()) {
	                return el;
	            }
	            return null; // retry if not clickable
	        }
	    });
	    return element;
	}
	// داخل WaitUtils.java
	public void waitAndClick(WebElement element, int timeoutInSeconds) {
	    WebElement el = waitForElementToBeClickable(element, timeoutInSeconds);
	    el.click();
	}
	
	// WaitUtils.java
	public WebElement waitForToastMessage(By locator, int timeoutInSeconds) {
	    FluentWait<WebDriver> wait = new FluentWait<>(driver)
	            .withTimeout(Duration.ofSeconds(timeoutInSeconds))
	            .pollingEvery(Duration.ofMillis(500))
	            .ignoring(NoSuchElementException.class, StaleElementReferenceException.class);

	    return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}



	
	public WebElement waitForElementToBeClickable(WebElement element, int timeoutInSeconds) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
		return wait.until(ExpectedConditions.elementToBeClickable(element));
	}
    public WebElement waitForElementToBeVisible2(By locator, int timeoutInSeconds) {
        FluentWait<WebDriver> wait = new FluentWait<>(driver)
            .withTimeout(Duration.ofSeconds(timeoutInSeconds))  
            .pollingEvery(Duration.ofMillis(500))         
            .ignoring(NoSuchElementException.class);         
        // ترجع العنصر بعد ما يظهر
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }


	public WebElement waitForElementPresence(By locator, int timeoutInSeconds) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}
	public WebElement waitForElementToBeVisible1(By locator, int timeoutInSeconds) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
	    return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	public WebElement waitForElementToBeClickable1(By locator, int timeoutInSeconds) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
	    return wait.until(ExpectedConditions.elementToBeClickable(locator));
	}

}



