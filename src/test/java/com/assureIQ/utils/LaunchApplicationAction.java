package com.assureIQ.utils;

import org.openqa.selenium.WebDriver;

import com.fasterxml.jackson.databind.JsonNode;

public class LaunchApplicationAction implements ActionStrategy {

	@Override
	public String execute(JsonNode actionNode, WebDriver driver) {

		System.out.println("Launching the application...");
		try {
			String url = actionNode.path("parameter").path("text").asText();
			if (url != null && !url.isEmpty()) {
				ActionUtils.get(url);
				System.out.println("Navigated to URL: " + url);
				return "Success";
			} else {
				return "URL is missing or empty in the actionNode.";
			}
		} catch (Exception e) {
			return "Error during navigation to URL: " + e.getMessage();
		}
	}

}
