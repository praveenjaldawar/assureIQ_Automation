package com.assureIQ.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.fasterxml.jackson.databind.JsonNode;

public class ClickAction implements ActionStrategy {

	@Override
	public String execute(JsonNode actionNode, WebDriver driver) {

		String locatorType = actionNode.path("parameter").path("locatorType").asText(null);
		String locatorValue = actionNode.path("parameter").path("locatorValue").asText(null);

		// Resolve all placeholders in the locatorValue
		locatorValue = PropertiesLoader.resolvePlaceholders(locatorValue);
		
		try {
			// Locate the element with the resolved locatorValue
			WebElement element = ActionUtils.getElement(driver, locatorType, locatorValue);

			if (element != null) {
				ActionUtils.click(element);
				return "Click executed successfully";
			} else {
				return "Element not found for Click";
			}
		} catch (Exception e) {
			return "Exception in ClickAction: " + e.getMessage();
		}
	}
}
