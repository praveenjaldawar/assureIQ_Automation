package com.assureIQ.utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.assureIQ.base.TestBase;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.fasterxml.jackson.databind.JsonNode;

public class ActionHandler {

	private static int stepNumber = 1;

	public static ActionStrategy getActionStrategy(String methodName) {
		switch (methodName) {
		case "launchApplication":
			return new LaunchApplicationAction();
		case "getCurrentURL":
			return new CurrentURLAction();
		case "sendKeys":
			return new SendKeysAction();
		case "multisessionURL":
			return new MultiSessionURLAction();
		case "click":
			return new ClickAction();
		case "click2":
			return new ClickAction();
		case "jsClick":
			return new JavascriptClickAction();
		case "switchToFrame":
			return new SwitchToFrameAction();
		case "selectFrameByIndex":
			return new SelectFrameByIndexAction();
		case "switchToParentFrame":
			return new SwitchToParentFrameAction();
		case "switchToDefaultFrame":
			return new SwitchToDefaultFrameAction();
		case "highlightElement":
			return new HighlightElementAction();
		case "verifyPageTitle":
			return new PageTitleAction();
		case "verifyExactLabel":
			return new ExactLabelAction();
		case "verifyElementEnabled":
			return new ElementEnabledAction();
		case "verifyAttribute":
			return new ElementAttributeAction();
		case "selectByVisibleText":
			return new SelectByVisibleText();
		case "selectDate":
			return new SelectDateAction();
		case "waitForElementVisibile":
			return new WaitForElementVisibileAction();
		case "saveUniqueCode":
			return new SaveUniqueCodeAction();
		case "issueCode":
			return new IssueCodeAction();
		case "verifyConfirmationMsg":
			return new ConfirmationMessageAction();
		case "enterCode":
			return new EnterCodeAction();
		case "enterIssueCode":
			return new EnterIssueCodeAction();
		case "actionPlanUcode":
			return new ActionPlanUCodeAction();
		case "enterActionPlanUcode":
			return new EnterActionPlanUCodeAction();
		case "moveToElement":
			return new MoveToElementAction();
		case "scrollToViewElement":
			return new ScrollToViewElementAction();
		case "assureIQIcon":
			return new AssureIQAction();
		case "selectDepartmentOption":
			return new SelectDepartmentAction();
		case "selectUserOption":
			return new SelectUserAction();
		case "waitForElement":
			return new WaitForElementAction();
		case "processInitiationDate":
			return new InitiationDateAction();
		case "processIdentificationDate":
			return new IdentificationDateAction();
		case "processTargetDate":
			return new TargetDateAction();
		case "checkDiffDates":
			return new DiffDatesAction();
		case "targetDateCalendar":
			return new TargetDateCalendarAction();
		case "handleAlert":
			return new AlertAction();
		case "isElementDisplayed":
			return new IsElementDisplayedAction();
		case "radioButtonSelection":
			return new RadioButtonSelection();

		// Add other cases here
		default:
			throw new IllegalArgumentException("Unknown method: " + methodName);
		}
	}

	public static String execute(String methodName, WebDriver driver, JsonNode actionNode) {
		ActionStrategy action;

		try {
			// Get the ActionStrategy using the method
			action = getActionStrategy(methodName);
		} catch (IllegalArgumentException e) {
			String errorMessage = "Unknown action: " + methodName;
			System.err.println(errorMessage);
			Assert.fail(errorMessage); // Terminate the session immediately
			throw e; // Ensure the exception is propagated to stop further execution
		}

		if (action != null) {
			try {
				String result = action.execute(actionNode, driver);

				// Conditional logic for specific methods
				if ("launchApplication".equals(methodName) || "sendKeys".equals(methodName)
						|| "click".equals(methodName)) {
//					logStep(driver, actionNode, "Specific method logging step executed.");
					logStep(driver, actionNode, methodName, "Specific method logging step executed.");
				} else {
					return result;
				}

				return result;
			} catch (Exception e) {
				handleException(driver, actionNode, e, "An unexpected exception occurred.");
				Assert.fail(e.getMessage()); // Terminate the session immediately
				throw e; // Ensure the exception is propagated to stop further execution
			}
		} else {
			String errorMessage = "Action returned null: " + methodName;
			System.err.println(errorMessage);
			Assert.fail(errorMessage); // Terminate the session immediately
			throw new RuntimeException(errorMessage); // Ensure the exception is propagated to stop further execution
		}
	}

	private static void handleException(WebDriver driver, JsonNode actionNode, Exception e, String customMessage) {
		String stepDescription = actionNode.path("parameter").path("stepDescription").asText();
		String acceptanceCriteria = actionNode.path("parameter").path("acceptanceCriteria").asText();
		String errorMessage = customMessage;

		logException(driver, stepDescription, acceptanceCriteria, errorMessage);
	}

//	private static void logStep(WebDriver driver, JsonNode actionNode, String result) {
//
//		String stepDescription = actionNode.path("parameter").path("stepDescription").asText();
//		String acceptanceCriteria = actionNode.path("parameter").path("acceptanceCriteria").asText();
//		String actualResult = actionNode.path("parameter").path("acceptanceCriteria").asText();
//
//		String[][] data = {
//				{ "<b>Step No</b>", "<b>Step Description</b>", "<b>Acceptance Criteria</b>", "<b>Actual Result</b>" },
//				{ String.valueOf(stepNumber++), stepDescription, acceptanceCriteria, actualResult } };
//
//		Markup tableMarkup = MarkupHelper.createTable(data);
//		String modifiedMarkup = modifyColumnWidth(tableMarkup.getMarkup());
//
//		// Capture screenshot
//		String screenshotPath = captureScreenshot(driver, "Step_" + (stepNumber - 1));
//		TestBase.test.log(Status.PASS, modifiedMarkup,
//				MediaEntityBuilder.createScreenCaptureFromBase64String(screenshotPath).build());
//	}

	private static void logStep(WebDriver driver, JsonNode actionNode, String methodName, String result) {

		String stepDescription = actionNode.path("parameter").path("stepDescription").asText();
		String acceptanceCriteria = actionNode.path("parameter").path("acceptanceCriteria").asText();
		String actualResult = actionNode.path("parameter").path("actualResult").asText();

		String[][] data = {
				{ "<b>Step No</b>", "<b>Step Description</b>", "<b>Acceptance Criteria</b>", "<b>Actual Result</b>" },
				{ String.valueOf(stepNumber++), stepDescription, acceptanceCriteria, actualResult } };

		Markup tableMarkup = MarkupHelper.createTable(data);
		String modifiedMarkup = modifyColumnWidth(tableMarkup.getMarkup());

		String screenshotPath = captureScreenshot(driver, "Step_" + (stepNumber - 1));
		TestBase.test.log(Status.PASS, modifiedMarkup,
				MediaEntityBuilder.createScreenCaptureFromBase64String(screenshotPath).build());
	}

	private static void logException(WebDriver driver, String stepDescription, String acceptanceCriteria,
			String errorMessage) {
		String[][] data = {
				{ "<b>Step No</b>", "<b>Step Description</b>", "<b>Acceptance Criteria</b>", "<b>Actual Result</b>" },
				{ String.valueOf(stepNumber++), stepDescription, acceptanceCriteria, errorMessage } };

		Markup tableMarkup = MarkupHelper.createTable(data);
		String modifiedMarkup = modifyColumnWidth(tableMarkup.getMarkup());

		// Capture screenshot
		String screenshotPath = captureScreenshot(driver, "Step_" + (stepNumber - 1));
		TestBase.test.log(Status.FAIL, modifiedMarkup,
				MediaEntityBuilder.createScreenCaptureFromBase64String(screenshotPath).build());
	}

	private static String captureScreenshot(WebDriver driver, String screenshotName) {
		String scrBase64 = null;
		try {
			String dateName = new SimpleDateFormat("dd_MMM_yyyy_hh_mm_ss").format(new Date());
			TakesScreenshot ts = (TakesScreenshot) driver;
			scrBase64 = ts.getScreenshotAs(OutputType.BASE64);
			File source = OutputType.FILE.convertFromBase64Png(scrBase64);
			String destination = System.getProperty("user.dir") + "//screenshots//" + screenshotName + " - " + dateName
					+ ".png";
			File finalDestination = new File(destination);
			FileUtils.copyFile(source, finalDestination);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return scrBase64;
	}

	private static String modifyColumnWidth(String originalMarkup) {

		// Add CSS style to adjust the column width
		String modifiedMarkup = originalMarkup.replaceAll("<table>", "<table style=\"width: 100px;\">");
		modifiedMarkup = modifiedMarkup.replaceAll("<th>", "<th style=\"width: 25px\"; >");
		modifiedMarkup = modifiedMarkup.replaceAll("<td>",
				"<td style=\"max-width: 25px; vertical-align:top!important; word-break: break-all; white-space: normal; word-break: keep-all\";>");
		return modifiedMarkup;
	}
}
