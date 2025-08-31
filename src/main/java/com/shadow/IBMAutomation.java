package com.shadow;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class IBMAutomation {

	public static void main(String[] args) {
		
		ChromeOptions chromeOption = new ChromeOptions();
		chromeOption.addArguments("--start-maximized");

		WebDriver wd = new ChromeDriver(chromeOption);
		wd.get("https://www.ibm.com/in-en");
		
		WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(20));
		
		By parentDOMLoactor = By.cssSelector("c4d-megamenu-top-nav-menu[menu-label=\"Hybrid Cloud\"]");
		
		WebElement parentDOM = wait.until(ExpectedConditions.elementToBeClickable(parentDOMLoactor));
		
		SearchContext showcontext = parentDOM.getShadowRoot();
		
		
		
		By childDOMLocator = By.cssSelector("a[data-attribute3=\"Hybrid Cloud\"]");
		
		WebElement childDOMLink = showcontext.findElement(childDOMLocator);
		
		childDOMLink.click();
		
				
				

		
		By insideDOMLoactor = By.cssSelector("c4d-megamenu-category-heading[title='IT infrastructure']");
		
		WebElement infraITlink = wait.until(ExpectedConditions.visibilityOfElementLocated(insideDOMLoactor));
		
		infraITlink.click();
		


		
		
		
		

	}

}
