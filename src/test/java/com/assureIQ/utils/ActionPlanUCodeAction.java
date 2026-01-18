package com.assureIQ.utils;

import org.openqa.selenium.WebDriver;

import com.fasterxml.jackson.databind.JsonNode;

public class ActionPlanUCodeAction implements ActionStrategy {

	@Override
	public String execute(JsonNode actionNode, WebDriver driver) {
		
		ActionUtils.actionPlanUcode();
		return "Successfully returned 'Issue Code'";
	}

}
