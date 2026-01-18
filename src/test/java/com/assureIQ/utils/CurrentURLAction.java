package com.assureIQ.utils;

import org.openqa.selenium.WebDriver;

import com.fasterxml.jackson.databind.JsonNode;

public class CurrentURLAction implements ActionStrategy {

	@Override
	public String execute(JsonNode actionNode, WebDriver driver) {
		try {
			// Call the getCurrentURL method
			ActionUtils.getCurrentURL();
			return "Success";
		} catch (Exception e) {
			System.err.println("An error occurred: " + e.getMessage());
			e.printStackTrace();
			return "Current URL is not matched";
		}
	}

}
