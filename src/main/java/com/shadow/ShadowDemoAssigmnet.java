package com.shadow;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ShadowDemoAssigmnet {

	public static void main(String[] args) {

		ChromeOptions chromeOption = new ChromeOptions();
		chromeOption.addArguments("--start-maximized");

		WebDriver wd = new ChromeDriver(chromeOption);
		wd.get("https://jatin99.github.io/ShadowDomAssignment/");

		By emailSelector = By.cssSelector("input#email");
		WebElement emailLocator = wd.findElement(emailSelector);
		emailLocator.sendKeys("Shaji");

		By headerlocator = By.cssSelector("div.header");
		String headerTest = wd.findElement(headerlocator).getText();

		System.out.println(headerTest);

		By nameLocator = By.cssSelector("input[name='username']");
		WebElement name = wd.findElement(nameLocator);
		name.sendKeys("1234");

		By submitLocator = By.cssSelector("button[type='submit']");

		WebElement submitbutton = wd.findElement(submitLocator);
		String submitText = submitbutton.getText();

		System.out.println(submitText);

		By combinedTextLocator = By.cssSelector("div.main.header");
		WebElement combinetest = wd.findElement(combinedTextLocator);

		String combinetestText = combinetest.getText();

		System.out.println(combinetestText);

		By listItemlOcator = By.cssSelector("ul>li");
		WebElement itemlocatorelement = wd.findElement(listItemlOcator);
		System.out.println(itemlocatorelement.getText());

		List<WebElement> itemLocator = wd.findElements(listItemlOcator);
		System.out.println(itemLocator.size());

		By thirdListLocator = By.cssSelector("ul>li:nth-child(3)");
		WebElement childList = wd.findElement(thirdListLocator);

		System.out.println(childList.getText());

		By spanLocator = By.cssSelector("div>span");
		WebElement span = wd.findElement(spanLocator);

		System.out.println(span.getText());

		By checkboxLocator = By.cssSelector("input:checked");
		WebElement checkBox = wd.findElement(checkboxLocator);

		System.out.println(checkBox.getText());

		By shadowParentLocator = By.xpath("//my-component");

		WebElement shadowParent = wd.findElement(shadowParentLocator);
		SearchContext showcontext = shadowParent.getShadowRoot();

		By InsideDOMLocator = By.cssSelector("div.header");
		WebElement insideDOM = showcontext.findElement(InsideDOMLocator);
		
		System.out.println(insideDOM.getText());

		if (wd != null) {
		    wd.quit(); 
		}

	}

}
