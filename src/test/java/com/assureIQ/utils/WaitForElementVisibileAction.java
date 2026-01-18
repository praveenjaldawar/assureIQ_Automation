package com.assureIQ.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.fasterxml.jackson.databind.JsonNode;

public class WaitForElementVisibileAction implements ActionStrategy {

	@Override
	public String execute(JsonNode actionNode, WebDriver driver) {

		String locatorType = actionNode.path("parameter").path("locatorType").asText(null);
		String locatorValue = actionNode.path("parameter").path("locatorValue").asText(null);

		WebElement element = ActionUtils.getElement(driver, locatorType, locatorValue);

		if (element != null) {
			String value = actionNode.path("parameter").path("wait").asText();
			ActionUtils.waitForElementVisibile(element, Integer.parseInt(value));
			return "Element is visible";
		} else {
			return "Element is not visible";
		}
	}

}
