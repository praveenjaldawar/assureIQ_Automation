package com.assureIQ.utils;

import org.openqa.selenium.WebDriver;

import com.fasterxml.jackson.databind.JsonNode;

public class IssueCodeAction implements ActionStrategy {

	@Override
	public String execute(JsonNode actionNode, WebDriver driver) {

		ActionUtils.issueCode();
		return "Successfully returned 'Issue Code'";
	}
}
