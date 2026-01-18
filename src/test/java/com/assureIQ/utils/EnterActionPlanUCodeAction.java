package com.assureIQ.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.fasterxml.jackson.databind.JsonNode;

public class EnterActionPlanUCodeAction implements ActionStrategy {

	@Override
	public String execute(JsonNode actionNode, WebDriver driver) {
		
		String locatorType = actionNode.path("parameter").path("locatorType").asText(null);
		String locatorValue = actionNode.path("parameter").path("locatorValue").asText(null);

		WebElement element = ActionUtils.getElement(driver, locatorType, locatorValue);

		if (element != null) {
			ActionUtils.enterActionPlanUcode(element);
			return "Successfully entered Action Plan Ucode";
		} else {
			return "Failed to enter Action Plan Ucode";
		}
	}

}
