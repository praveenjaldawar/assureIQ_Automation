package com.assureIQ.utils;

import org.openqa.selenium.WebDriver;

import com.fasterxml.jackson.databind.JsonNode;

public class SwitchToParentFrameAction implements ActionStrategy {

	@Override
	public String execute(JsonNode actionNode, WebDriver driver) {

		try {
			ActionUtils.SwitchToParentFrameAction();
			return "Success";
		} catch (Exception e) {
			System.out.println("Failed to switch to Parent frame: " + e.getMessage());
			e.printStackTrace();
			return "Failed to switch to Parent frame";
		}
	}

}
