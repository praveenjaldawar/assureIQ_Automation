package com.assureIQ.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.fasterxml.jackson.databind.JsonNode;

public class SelectByVisibleText implements ActionStrategy {

	@Override
	public String execute(JsonNode actionNode, WebDriver driver) {

		String locatorType = actionNode.path("parameter").path("locatorType").asText(null);
		String locatorValue = actionNode.path("parameter").path("locatorValue").asText(null);

		WebElement element = ActionUtils.getElement(driver, locatorType, locatorValue);

		if (element != null) {

			String text = actionNode.path("parameter").path("text").asText();

			ActionUtils.selectByVisibleText(element, text);
			return "Text is in the dropdown, visible, and clicked successfully.";
		} else {
			return "Not found";
		}
	}

}
