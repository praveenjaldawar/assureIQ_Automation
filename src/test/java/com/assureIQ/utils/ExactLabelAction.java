package com.assureIQ.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.fasterxml.jackson.databind.JsonNode;

public class ExactLabelAction implements ActionStrategy {

	@Override
	public String execute(JsonNode actionNode, WebDriver driver) {

		String locatorType = actionNode.path("parameter").path("locatorType").asText(null);
		String locatorValue = actionNode.path("parameter").path("locatorValue").asText(null);

		WebElement element = ActionUtils.getElement(driver, locatorType, locatorValue);
		String expectedValue = actionNode.path("parameter").path("expectedText").asText(null);

		if (element != null && expectedValue != null) {
			ActionUtils.verifyExactLabel(element, expectedValue);
			return "Successfully verified Page Title";
		} else {
			return "Page Title not matched";
		}
	}

}
