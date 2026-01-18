package com.assureIQ.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.fasterxml.jackson.databind.JsonNode;

public class ConfirmationMessageAction implements ActionStrategy {

	@Override
	public String execute(JsonNode actionNode, WebDriver driver) {

		String locatorType = actionNode.path("parameter").path("locatorType").asText(null);
		String locatorValue = actionNode.path("parameter").path("locatorValue").asText(null);

		WebElement element = ActionUtils.getElement(driver, locatorType, locatorValue);
		String expectedValue = actionNode.path("parameter").path("expectedText").asText(null);

		if (element != null && expectedValue != null) {
			ActionUtils.verifyConfirmationMsg(element, expectedValue);
			return "Successfully validated Confirmation message";
		} else {
			return "Failed to validated Confirmation message";
		}
	}
}
