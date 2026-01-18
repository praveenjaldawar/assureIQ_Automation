package com.assureIQ.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.fasterxml.jackson.databind.JsonNode;

public class RadioButtonSelection implements ActionStrategy {

	@Override
    public String execute(JsonNode actionNode, WebDriver driver) {
        try {
            // Extract the "radioBtn" value
            String radioBtnValue = actionNode.path("parameter").path("radioBtn").asText(null);

            // Determine the actions based on the "radioBtn" value
            JsonNode actionsNode;
            if ("Yes".equalsIgnoreCase(radioBtnValue)) {
                actionsNode = actionNode.path("parameter").path("trueSteps");
            } else if ("No".equalsIgnoreCase(radioBtnValue)) {
                actionsNode = actionNode.path("parameter").path("falseSteps");
            } else if ("Other".equalsIgnoreCase(radioBtnValue)) {
                actionsNode = actionNode.path("parameter").path("trueSteps");
            }else {
                System.out.println("Invalid radio button value: " + radioBtnValue);
                return "Invalid radio button value";
            }

            // Execute the actions in the selected action list
            for (JsonNode action : actionsNode) {
                String methodName = action.path("methodname").asText(null);

                if (methodName == null || methodName.isEmpty()) {
                    System.out.println("Empty or invalid method name encountered. Skipping...");
                    continue;
                }

                System.out.println("Executing method: " + methodName);

                // Extract parameters for the method
                JsonNode parameterNode = action.path("parameter");
                String locatorType = parameterNode.path("locatorType").asText(null);
                String locatorValue = parameterNode.path("locatorValue").asText(null);

                WebElement element = null;
                if (locatorType != null && locatorValue != null) {
                    element = ActionUtils.getElement(driver, locatorType, locatorValue);
                }

                // Execute the action based on the method name
                ActionHandler.getActionStrategy(methodName).execute(action, driver);
            }

            return "Success";

        } catch (Exception e) {
            System.out.println("Exception occurred while executing actions: " + e.getMessage());
            e.printStackTrace();
            return e.getMessage();
        }
    }
}
