package com.assureIQ.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.fasterxml.jackson.databind.JsonNode;

public class MultiSessionURLAction implements ActionStrategy {

	@Override
	public String execute(JsonNode actionNode, WebDriver driver) {

//		String currentURL = driver.getCurrentUrl();
//		String expectedURL = PropertiesLoader
//				.resolvePlaceholders(actionNode.path("parameter").path("expectedURL").asText());
//
//		if (currentURL != null && !currentURL.equals(expectedURL)) {
//
//			String locatorType = actionNode.path("parameter").path("locatorType").asText(null);
//			String locatorValue = actionNode.path("parameter").path("locatorValue").asText(null);
//
//			WebElement element = ActionUtils.getElement(driver, locatorType, locatorValue);
//
//			if (element != null) {
//				ActionUtils.multiSessionURL(element);
//				return "Successfully clicked on Multi-session window";
//			} else {
//				return "Multi-Session window is not displayed";
//			}
//		}

		String locatorType = actionNode.path("parameter").path("locatorType").asText(null);
		String locatorValue = actionNode.path("parameter").path("locatorValue").asText(null);

		WebElement element = ActionUtils.getElement(driver, locatorType, locatorValue);

		if (element != null) {
			ActionUtils.multiSessionURL(element);
			return "Successfully clicked on Multi-session window";
		} else {
			return "Multi-Session window is not displayed";
		}
	}
}
