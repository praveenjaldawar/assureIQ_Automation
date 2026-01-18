package com.assureIQ.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.fasterxml.jackson.databind.JsonNode;

public class SelectDepartmentAction implements ActionStrategy {

	@Override
	public String execute(JsonNode actionNode, WebDriver driver) {

		String validDeptCodeDesc = actionNode.path("parameter").path("validDeptCodeDesc").asText(null);
		String validDeptCodeKey = actionNode.path("parameter").path("validDeptCodeKey").asText(null);

		String locatorType = actionNode.path("parameter").path("locatorType").asText(null);
		String locatorValue = actionNode.path("parameter").path("locatorValue").asText(null);

//		WebElement element = ActionUtils.getElement(driver, locatorType, locatorValue);
//
//		if (validDeptCodeDesc != null && validDeptCodeKey != null && element != null) {
//			ActionUtils.selectDepartmentOption(validDeptCodeDesc, validDeptCodeKey, element);
//			return "Click successfully";
//		} else {
//			return "Element not found for Click";
//		}

		// Resolve placeholders if any
		validDeptCodeDesc = PropertiesLoader.resolvePlaceholders(validDeptCodeDesc);
		validDeptCodeKey = PropertiesLoader.resolvePlaceholders(validDeptCodeKey);

		try {
			WebElement element = ActionUtils.getElement(driver, locatorType, locatorValue);

			if (validDeptCodeDesc != null && validDeptCodeKey != null && element != null) {
				ActionUtils.selectDepartmentOption(validDeptCodeDesc, validDeptCodeKey, element);
				return "Click successfully";
			} else {
				return "Element not found for Click";
			}
		} catch (Exception e) {
			return "Exception in ClickAction: " + e.getMessage();
		}
	}
}
