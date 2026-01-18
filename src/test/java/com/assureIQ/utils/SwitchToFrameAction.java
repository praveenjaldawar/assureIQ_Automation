package com.assureIQ.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.fasterxml.jackson.databind.JsonNode;

public class SwitchToFrameAction implements ActionStrategy {

	@Override
	public String execute(JsonNode actionNode, WebDriver driver) {

		String locatorType = actionNode.path("parameter").path("locatorType").asText(null);
		String locatorValue = actionNode.path("parameter").path("locatorValue").asText(null);

		WebElement element = ActionUtils.getElement(driver, locatorType, locatorValue);

		try {
			ActionUtils.switchToFrame(element);
			return "Success";
		} catch (Exception e) {
			System.out.println("Failed to switch to frame: " + e.getMessage());
			e.printStackTrace();
			return "Failed to switch to frame";
		}
	}
}
