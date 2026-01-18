package com.assureIQ.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.fasterxml.jackson.databind.JsonNode;

public class DiffDatesAction implements ActionStrategy {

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
				ActionUtils.checkDateDiff(element, value);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return locatorValue;
	}
}
