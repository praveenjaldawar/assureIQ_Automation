package com.assureIQ.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.fasterxml.jackson.databind.JsonNode;

public class IsElementDisplayedAction implements ActionStrategy {

	@Override
	public String execute(JsonNode actionNode, WebDriver driver) {
		try {
			// Get the WebElement using FrameworkUtils
			String locatorType = actionNode.path("parameter").path("locatorType").asText();
			String locatorValue = actionNode.path("parameter").path("locatorValue").asText();

			WebElement element = ActionUtils.getElement(driver, locatorType, locatorValue);

			JsonNode actionsNode;

			// Decide which steps to execute based on element visibility
			if (element == null) {
				System.out.println("Element not found. Executing 'falseSteps'.");
				actionsNode = actionNode.path("parameter").path("falseSteps");
			} else {
				System.out.println("Element found. Executing 'trueSteps'.");
				actionsNode = actionNode.path("parameter").path("trueSteps");
			}

			// Execute actions in the corresponding steps
			for (JsonNode action : actionsNode) {
				String methodName = action.path("methodname").asText();

				// Log and skip if methodname is empty
				if (methodName.isEmpty()) {
					System.out.println("Empty method name encountered. Skipping...");
					continue;
				}

				System.out.println("Executing method: " + methodName);

				// Call the corresponding action strategy
				ActionHandler.getActionStrategy(methodName).execute(action, driver);
			}
			return "Success";

		} catch (Exception e) {
			System.out.println("Exception occurred while executing isDisplayed action: " + e.getMessage());
			e.printStackTrace();
			return e.getMessage();
		}
	}
}
