package com.assureIQ.utils;

import org.openqa.selenium.WebDriver;

import com.fasterxml.jackson.databind.JsonNode;

public class AlertAction implements ActionStrategy {

	@Override
	public String execute(JsonNode actionNode, WebDriver driver) {

		ActionUtils.handleAlert();
		return null;
	}

}
