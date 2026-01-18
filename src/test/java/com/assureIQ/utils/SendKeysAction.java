package com.assureIQ.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.fasterxml.jackson.databind.JsonNode;

public class SendKeysAction implements ActionStrategy {

	@Override
	public String execute(JsonNode actionNode, WebDriver driver) {

		String locatorType = actionNode.path("parameter").path("locatorType").asText();
		String locatorValue = actionNode.path("parameter").path("locatorValue").asText();

		try {
			// Locate the element
			WebElement element = ActionUtils.getElement(driver, locatorType, locatorValue);

			if (element != null) {
				// Retrieve the "text" value
				String value = actionNode.path("parameter").path("text").asText();

				// Check if the value is a placeholder
				if (value.startsWith("${") && value.endsWith("}")) {
					String key = value.substring(2, value.length() - 1);
					value = PropertiesLoader.getProperty(key);
				}

				ActionUtils.sendKeys(element, value);
				return "Success";
			}
		} catch (Exception e) {
			return "Exception in SendKeysAction: " + e.getMessage();
		}
		return locatorValue;
	}

}
