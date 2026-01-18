package com.assureIQ.utils;

import org.openqa.selenium.WebDriver;

import com.fasterxml.jackson.databind.JsonNode;

public class SelectFrameByIndexAction implements ActionStrategy {

	@Override
	public String execute(JsonNode actionNode, WebDriver driver) {
		String locatorValue = actionNode.path("parameter").path("locatorValue").asText(null);

		try {
			ActionUtils.selectFrameByIndexAction(Integer.parseInt(locatorValue));
			return "Success";
		} catch (Exception e) {
			System.out.println("Failed to switch to frame: " + e.getMessage());
			e.printStackTrace();
			return "Failed to switch to frame";
		}
	}
}
