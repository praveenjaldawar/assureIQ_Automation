package com.assureIQ.utils;

import org.openqa.selenium.WebDriver;

import com.fasterxml.jackson.databind.JsonNode;

public class WaitForElementAction implements ActionStrategy {

	@Override
	public String execute(JsonNode actionNode, WebDriver driver) {

		String value = actionNode.path("parameter").path("wait").asText();
		try {
			ActionUtils.waitForElement(Integer.parseInt(value));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "Successfully wait an element before performing action";
	}

}
