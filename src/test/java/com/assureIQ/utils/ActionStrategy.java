package com.assureIQ.utils;

import org.openqa.selenium.WebDriver;

import com.fasterxml.jackson.databind.JsonNode;

public interface ActionStrategy {

	String execute(JsonNode actionNode, WebDriver driver);
}
