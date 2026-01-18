package com.assureIQ.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.fasterxml.jackson.databind.JsonNode;

public class SelectUserAction implements ActionStrategy {

	@Override
	public String execute(JsonNode actionNode, WebDriver driver) {

		String validUserCodeKey = actionNode.path("parameter").path("validUserCodeKey").asText(null);

		String locatorType = actionNode.path("parameter").path("locatorType").asText(null);
		String locatorValue = actionNode.path("parameter").path("locatorValue").asText(null);

		validUserCodeKey = PropertiesLoader.resolvePlaceholders(validUserCodeKey);

		try {

			WebElement element = ActionUtils.getElement(driver, locatorType, locatorValue);

			if (validUserCodeKey != null && element != null) {
				ActionUtils.selectUserOption(validUserCodeKey, element);
				return "Click successfully";
			} else {
				return "Element not found for Click";
			}
		} catch (Exception e) {
			return "Exception in ClickAction: " + e.getMessage();
		}
	}

}
