package com.assureIQ.utils;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.assureIQ.base.TestBase;
import com.assureIQ.strings.CommonStrings;
import com.fasterxml.jackson.databind.JsonNode;

public class ActionUtils extends TestBase {

	public static String applicationURL = null;
	public static String uniqueCode = null;
	public static String processIssueCode = null;
	public static String actionPlanUniqueCode = null;
	public static String initiationDate = null;
	public static String identificationDate = null;
	public static String targetDate = null;
	private static String delimiter = null;

	public static int n = 0;
	public static double screenshotCounter = 0;

	protected static WebElement getElement(WebDriver driver, String locatorType, String locatorValue) {

		try {
			switch (locatorType.toLowerCase()) {
			case "id":
				return driver.findElement(By.id(locatorValue));
			case "name":
				return driver.findElement(By.name(locatorValue));
			case "xpath":
				return driver.findElement(By.xpath(locatorValue));
			case "css":
				return driver.findElement(By.cssSelector(locatorValue));
			case "class":
				return driver.findElement(By.className(locatorValue));
			case "tag":
				return driver.findElement(By.tagName(locatorValue));
			case "linktext":
				return driver.findElement(By.linkText(locatorValue));
			case "partiallinktext":
				return driver.findElement(By.partialLinkText(locatorValue));
			default:
				System.err.println("Invalid locator type: " + locatorType);
				return null;
			}
		} catch (NoSuchElementException e) {
			System.err.println("Element not found using " + locatorType + " with value: " + locatorValue);
			return null;
		}
	}

	protected static List<WebElement> getElements(WebDriver driver, String locatorType, String locatorValue) {
		try {
			switch (locatorType.toLowerCase()) {
			case "xpath":
				return driver.findElements(By.xpath(locatorValue));
			default:
				System.out.println("Invalid locator type: " + locatorType);
				return null;
			}
		} catch (Exception e) {
			System.out.println("Error locating element with " + locatorType + ": " + locatorValue);
			return null;
		}
	}

	protected static void get(String url) {
		driver.get(url);
	}

	protected static void getCurrentURL() {
		applicationURL = driver.getCurrentUrl();
		System.out.println("Application URL: " + applicationURL);
	}

	protected static void multiSessionURL(WebElement element) {
		String currentURL = driver.getCurrentUrl();
		System.out.println("After entering credentials, the application URL: " + currentURL);
		if (!(currentURL.equals(applicationURL + prop.getProperty("loginURL")))) {
			element.click();
		}
	}

	protected static void highlightElement(WebElement element) {
		try {
			// Check if element is in DOM
			if (element.isDisplayed()) {
				// Highlight the element with yellow background and red border
				((JavascriptExecutor) driver).executeScript("arguments[0].style.background='yellow'", element);
				((JavascriptExecutor) driver).executeScript("arguments[0].style.border='2px solid red'", element);

				// Reset styles
				((JavascriptExecutor) driver).executeScript("arguments[0].style.background=''", element);
				((JavascriptExecutor) driver).executeScript("arguments[0].style.border=''", element);
			}
		} catch (NoSuchElementException e) {
			System.err.println("Element not found in the DOM: " + e.getMessage());
			// Quit the driver
			driver.quit();
			throw e; // Optionally rethrow the exception to stop further execution
		}
	}

	protected static void sendKeys(WebElement element, String text) {
		element.clear();
		highlightElement(element);
		waitForElementVisibile(element, 1000);
		element.sendKeys(text); // Always send the actual text to the field
		((JavascriptExecutor) driver).executeScript("arguments[0].style.border=''", element);
	}

	protected static void click(WebElement element) {
//		highlightElement(element);
//		element.click();
		int attempts = 0;
		while (attempts < 3) { // Retry up to 3 times
			try {
				highlightElement(element);
				element.click();
				return; // Exit if successful
			} catch (Exception e) {
				attempts++;
				TestUtil.shortWait();
			}
		}
		throw new RuntimeException("Failed to click on the element after retries.");
	}

	protected static void jsClick(WebElement element) {
//		highlightElement(element);
//		((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
		int attempts = 0;
		while (attempts < 3) {
			try {
				highlightElement(element);
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
				return;
			} catch (Exception e) {
				attempts++;
				TestUtil.shortWait();
			}
		}
		throw new RuntimeException("Failed to JS click on the element after retries.");
	}

	protected static void switchToFrame(WebElement element) {
		driver.switchTo().frame(element);
	}

	protected static void selectFrameByIndexAction(int frameIndex) {
		driver.switchTo().frame(frameIndex);
	}

	protected static void SwitchToParentFrameAction() {
		driver.switchTo().parentFrame();
	}

	protected static void SwitchToDefaultFrameAction() {
		driver.switchTo().defaultContent();
	}

	protected static void verifyPageTitle(WebElement element, String expectedTitle) {
		highlightElement(element);
		String actualTitle = driver.getTitle();
		if (!actualTitle.equals(expectedTitle)) {
			throw new AssertionError("Expected title: " + expectedTitle + ", but got: " + actualTitle);
		}
	}

	protected static void verifyExactLabel(WebElement element, String expectedLabel) {
		String actualLabel = element.getText();
		if (!actualLabel.equals(expectedLabel)) {
			throw new AssertionError("Expected label: " + expectedLabel + ", but got: " + actualLabel);
		}
	}

	protected static void verifyElementEnabled(WebElement element) {
		// Highlight the element before verification
		highlightElement(element);

		// Perform the actual check
		if (!element.isEnabled()) {
			throw new AssertionError("Element is not enabled");
		}
	}

	protected static void verifyAttribute(WebElement element, String expectedAttribute) {
		String actualAttribute = element.getDomAttribute("value");
		if (!actualAttribute.equals(expectedAttribute)) {
			throw new AssertionError("Expected attribute: " + expectedAttribute + ", but got: " + actualAttribute);
		}
	}

	protected static void selectByVisibleText(WebElement element, String text) {
		highlightElement(element);
		Select select = new Select(element);
		select.selectByVisibleText(text);
	}

	protected static void waitForElementVisibile(WebElement element, int n) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(n));
			wait.until(ExpectedConditions.visibilityOf(element));
		} catch (NoSuchElementException e) {
			System.err.println("Element not found in the DOM: " + e.getMessage());
			driver.quit(); // Quit the driver
			throw e;
		} catch (TimeoutException e) {
			System.err.println(
					"Element was not visible within the specified timeout of " + n + " seconds: " + e.getMessage());
			driver.quit(); // Quit the driver
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			driver.quit();
			throw e;
		}
	}

//	protected static void saveUniqueCode(WebElement element) {
//		try {
//			String message = element.getText();
////			waitForElementVisibile(element, 60);
//			TestUtil.shortWait();
//			if (message.contains("/RET1")) {
//				message = message.replace("\n", " ").replace("\r", " ");
//				uniqueCode = StringUtils.substringBefore(message, " Home");
//			} else {
//				String[] str = message.split(": ");
//				TestUtil.mediumWait();
//				uniqueCode = str[1];
//			}
//			System.out.println("Issue Code is :" + uniqueCode);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}

	protected static void saveUniqueCode(WebElement element) {
		try {
			TestUtil.shortWait();
			String message = element.getText();
			String cleanedMessage = message.replace("\n", " ").replace("\r", " ");

			// Default value in case extraction fails
			uniqueCode = "";

			if (cleanedMessage.contains("/RET1")) {
				uniqueCode = StringUtils.substringBefore(cleanedMessage, " Home");
			} else {
				// Try to extract code using regex: looks for something after colon + space
				Pattern pattern = Pattern.compile(":\\s*(\\S+)");
				Matcher matcher = pattern.matcher(cleanedMessage);
				if (matcher.find()) {
					uniqueCode = matcher.group(1);
				} else {
					System.err.println("⚠️ Unexpected message format (no code found): '" + cleanedMessage + "'");
				}
			}

			System.out.println("✅ Issue Code is: " + uniqueCode);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	protected static void issueCode() {
		if (uniqueCode != null) {
			processIssueCode = uniqueCode;
		}
	}

	protected static void verifyConfirmationMsg(WebElement element, String expectedMessage) {
		String ConfirmationMsg = null;
		try {
			ConfirmationMsg = element.getText();
			String actualConfirmationMsg = ConfirmationMsg.replace("\n", " ").replace("\r", " ");
			System.out.println(actualConfirmationMsg);
			if (actualConfirmationMsg.contains(" Home")) {
				String selectiveReturnMsg = StringUtils.substringBeforeLast(actualConfirmationMsg, " Home");
				Assert.assertEquals(selectiveReturnMsg, expectedMessage);
			} else {
				Assert.assertEquals(actualConfirmationMsg, expectedMessage);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	protected static void enterCode(WebElement element) {
		element.clear();
		element.sendKeys("%" + uniqueCode + "%");
	}

	protected static void enterIssueCode(WebElement element) {
		element.clear();
		element.sendKeys("%" + processIssueCode + "%");
	}

	protected static void actionPlanUcode() {
		actionPlanUniqueCode = uniqueCode;
	}

	protected static void enterActionPlanUcode(WebElement element) {
		element.clear();
		element.sendKeys("%" + actionPlanUniqueCode + "%");
	}

	protected static void moveToElement(WebElement element) {
		new Actions(driver).moveToElement(element).click().perform();
	}

	protected static void scrollToViewElement(WebElement element) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
	}

	protected static void assureIQIcon(WebElement element) {
		TestUtil.mediumWait();

		if (element.getText() != null) {

			if (Integer.parseInt(element.getText()
					.replace(CommonStrings.OPENING_CURLY_BRACKET.getCommonStrings(),
							CommonStrings.EMPTY.getCommonStrings())
					.replace(CommonStrings.CLOSING_CURLY_BRACKET.getCommonStrings(),
							CommonStrings.EMPTY.getCommonStrings())
					.trim()) <= 0) {

				element.click();

				TestUtil.shortWait();
			}
		}
	}

	protected static void validateElement(WebElement element) {
		// Example validation logic
		if (element.isDisplayed() && element.isEnabled()) {
			System.out.println("Element is displayed and enabled.");
		} else {
			System.out.println("Element is not in a valid state.");
			throw new IllegalStateException("Element is not ready for interaction.");
		}
	}

	protected static void selectDepartmentOption(String validDeptCodeDesc, String validDeptCodeKey,
			WebElement departmentSearchTextBox) {
		if (validDeptCodeDesc != null && validDeptCodeKey != null) {
			// Type each character of the department description with delay
			for (char c : validDeptCodeDesc.toCharArray()) {
				departmentSearchTextBox.sendKeys(String.valueOf(c));
				try {
					Thread.sleep(100); // Delay between each keystroke
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}

			// Construct the XPaths for both possible formats
			String xpathWithSpace = "//ul[@class='select2-results__options']/li[text()='" + validDeptCodeDesc + " ( "
					+ validDeptCodeKey + " )']";
			String xpathWithoutSpace = "//ul[@class='select2-results__options']/li[text()='" + validDeptCodeDesc + "("
					+ validDeptCodeKey + ")']";

			try {
				// Try finding the element with space first, then without space if necessary
				WebElement initiatedBySearchTextboxValue = null;

				try {
					initiatedBySearchTextboxValue = driver.findElement(By.xpath(xpathWithSpace));
				} catch (NoSuchElementException e) {
					initiatedBySearchTextboxValue = driver.findElement(By.xpath(xpathWithoutSpace));
				}

				// Validate the found element
				validateElement(initiatedBySearchTextboxValue);

				// Wait briefly to ensure the element is interactable
				TestUtil.shortWait();

				// Click the dropdown option
				initiatedBySearchTextboxValue.click();
			} catch (NoSuchElementException e) {
				System.out.println("Department is not found");
			}
		}
	}

	protected static void selectUserOption(String validUserCodeKey, WebElement userSearchTextBox) {
		if (validUserCodeKey != null) {
			// Type each character of the user code key with delay
			for (char c : validUserCodeKey.toCharArray()) {
				userSearchTextBox.sendKeys(String.valueOf(c));
				try {
					Thread.sleep(100); // Delay between each keystroke
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}

//			// Construct the XPaths for both possible formats
//			String xpathWithSpace = "//ul[@class='select2-results__options']/li[starts-with(text(), '"
//					+ validUserCodeKey + ". ')]";
//			String xpathWithoutSpace = "//ul[@class='select2-results__options']/li[starts-with(text(), '"
//					+ validUserCodeKey + ".')]";
//
//			try {
//				// Try finding the element with space first, then without space if necessary
//				WebElement userSearchTextboxValue;
//				try {
//					userSearchTextboxValue = driver.findElement(By.xpath(xpathWithSpace));
//				} catch (NoSuchElementException e) {
//					userSearchTextboxValue = driver.findElement(By.xpath(xpathWithoutSpace));
//				}
//
//				// Validate the found element
//				validateElement(userSearchTextboxValue);
//
//				// Wait briefly to ensure the element is interactable
//				TestUtil.shortWait();
//
//				// Click the dropdown option
//				userSearchTextboxValue.click();
//			} catch (NoSuchElementException e) {
//				System.out.println("Task Allocation User is not found for respective department");
//			}

			String xpathWithSpace = "//ul[@class='select2-results__options']/li["
					+ "starts-with(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '"
					+ validUserCodeKey.toLowerCase() + ". ')]";

			String xpathWithoutSpace = "//ul[@class='select2-results__options']/li["
					+ "starts-with(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '"
					+ validUserCodeKey.toLowerCase() + ".')]";

			try {
				// Try finding the element with space first, then without space if necessary
				WebElement userSearchTextboxValue;
				try {
					userSearchTextboxValue = driver.findElement(By.xpath(xpathWithSpace));
				} catch (NoSuchElementException e) {
					userSearchTextboxValue = driver.findElement(By.xpath(xpathWithoutSpace));
				}

				// Validate the found element
				validateElement(userSearchTextboxValue);

				// Wait briefly to ensure the element is interactable
				TestUtil.shortWait();

				// Click the dropdown option
				userSearchTextboxValue.click();
			} catch (NoSuchElementException e) {
				System.out.println("Task Allocation User is not found for respective department");
			}
		}
	}

	protected static void waitForElement(int n) {
		try {
			Thread.sleep(n);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	protected static void getInitiationDate(WebElement element) {
		try {
			initiationDate = element.getDomAttribute("value");
			System.out.println(initiationDate);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	protected static void getIdentificationDate(WebElement element) {
		try {
			identificationDate = element.getDomAttribute("value");
			System.out.println(identificationDate);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	protected static void getTargetDate(WebElement element) {
		try {
			targetDate = element.getDomAttribute("value");
			System.out.println(targetDate);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	protected static void checkDateDiff(WebElement element, String text) throws ParseException {

		DateTimeFormatter formatter;
		long dateDiff = 0;

		boolean isLongFormat = false;

		// Check if the target date contains a textual month (e.g., "Sep")
		if (targetDate.matches(".*[a-zA-Z].*")) {
			// It contains a textual month, so it's a long date format
			isLongFormat = true;
		}

		if (targetDate.length() == 10) {
			if (targetDate.charAt(2) == '-' && targetDate.charAt(5) == '-') {
				delimiter = "-";
			} else if (targetDate.charAt(2) == '/' && targetDate.charAt(5) == '/') {
				delimiter = "/";
			} else if (targetDate.charAt(2) == ' ' && targetDate.charAt(5) == ' ') {
				delimiter = " ";
			}
		}

		if (isLongFormat) {
			if ("-".equals(delimiter)) {
				formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
			} else if ("/".equals(delimiter)) {
				formatter = DateTimeFormatter.ofPattern("dd/MMM/yyyy");
			} else if (" ".equals(delimiter)) {
				formatter = DateTimeFormatter.ofPattern("dd MMM yyyy");
			} else {
				formatter = DateTimeFormatter.ofPattern("dd MMM yyyy"); // Default formatter
			}
		} else {
			if ("-".equals(delimiter)) {
				formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
			} else if ("/".equals(delimiter)) {
				formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			} else if (" ".equals(delimiter)) {
				formatter = DateTimeFormatter.ofPattern("dd MM yyyy");
			} else {
				formatter = DateTimeFormatter.ofPattern("dd MM yyyy"); // Default formatter
			}
		}

		// Parse the dates
		LocalDate dateInitial = LocalDate.parse(identificationDate, formatter);
		LocalDate dateNext = LocalDate.parse(initiationDate, formatter);

		// Calculate the difference in days
		dateDiff = ChronoUnit.DAYS.between(dateInitial, dateNext) + 1;

		if (dateDiff > 3) {
			highlightElement(element);
			waitForElement(1000);
			element.sendKeys(text);
		}
	}

	protected static String selectDate(JsonNode actionNode) {
		try {
			JsonNode yearNode = actionNode.path("parameter").path("yearNode");
			JsonNode monthNode = actionNode.path("parameter").path("monthNode");
			JsonNode dateNode = actionNode.path("parameter").path("dateNode");

			String year = actionNode.path("parameter").path("year").asText();
			String month = actionNode.path("parameter").path("month").asText();
			String day = actionNode.path("parameter").path("day").asText();

			WebElement yearElement = getElement(driver, yearNode);
			if (yearElement != null) {
				try {
					selectDropdownByVisibleText(driver, yearElement, year);

					WebElement monthElement = getElement(driver, monthNode);
					if (monthElement != null) {
						selectDropdownByVisibleText(driver, monthElement, month);

						List<WebElement> dayElements = getElements(driver, dateNode);
						for (WebElement date : dayElements) {
							String dateText = date.getText();
							if (dateText.equals(day)) {
								String classAttribute = date.getDomAttribute("class");
								System.out.println("Class attribute: " + classAttribute);

								if (!classAttribute.equals("off available")) {
									waitForElement(1000);
									date.click();
									return "Successfully selected date: " + day + "/" + month + "/" + year;
								} else {
									System.out.println("The date is offline and cannot be selected: " + dateText);
								}
							}
						}
					}
				} catch (StaleElementReferenceException e) {
					System.out.println("StaleElementReferenceException encountered. Retrying...");
					return selectDate(actionNode); // Retry the flow
				}
			}
			return "Failed to select date: Element not found.";
		} catch (Exception e) {
			e.printStackTrace();
			return "Failed: " + e.getMessage();
		}
	}

	private static WebElement getElement(WebDriver driver, JsonNode elementNode) {
		String locatorType = elementNode.path("locatorType").asText();
		String locatorValue = elementNode.path("locatorValue").asText();
		try {
			By locator = getBy(locatorType, locatorValue);
			return waitForElement(driver, locator, 10);
		} catch (NoSuchElementException e) {
			System.err.println("Element not found using " + locatorType + " with value: " + locatorValue);
			return null;
		}
	}

	private static List<WebElement> getElements(WebDriver driver, JsonNode elementNode) {
		String locatorType = elementNode.path("locatorType").asText();
		String locatorValue = elementNode.path("locatorValue").asText();
		try {
			By locator = getBy(locatorType, locatorValue);
			return waitForElements(driver, locator, 10);
		} catch (NoSuchElementException e) {
			System.err.println("Elements not found using " + locatorType + " with value: " + locatorValue);
			return null;
		}
	}

	private static By getBy(String locatorType, String locatorValue) {
		switch (locatorType.toLowerCase()) {
		case "id":
			return By.id(locatorValue);
		case "name":
			return By.name(locatorValue);
		case "xpath":
			return By.xpath(locatorValue);
		case "css":
			return By.cssSelector(locatorValue);
		case "class":
			return By.className(locatorValue);
		case "tag":
			return By.tagName(locatorValue);
		case "linktext":
			return By.linkText(locatorValue);
		case "partiallinktext":
			return By.partialLinkText(locatorValue);
		default:
			throw new IllegalArgumentException("Invalid locator type: " + locatorType);
		}
	}

	private static WebElement waitForElement(WebDriver driver, By locator, int timeoutSeconds) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}

	private static List<WebElement> waitForElements(WebDriver driver, By locator, int timeoutSeconds) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
		return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
	}

	private static void selectDropdownByVisibleText(WebDriver driver, WebElement element, String option) {
		try {
			Select select = new Select(element);
			String selectedText = select.getFirstSelectedOption().getText();
			if (!selectedText.equals(option)) {
				waitForElement(1000);
				select.selectByVisibleText(option);
			}
		} catch (NoSuchElementException e) {
			System.err.println("Option not found: " + option);
		}
	}

	protected static String targetDateCalendar(JsonNode actionNode) {
		try {
			JsonNode yearNode = actionNode.path("parameter").path("yearNode");
			JsonNode monthNode = actionNode.path("parameter").path("monthNode");
			JsonNode dateNode = actionNode.path("parameter").path("dateNode");

			String year = actionNode.path("parameter").path("year").asText();
			String month = actionNode.path("parameter").path("month").asText();
			String day = actionNode.path("parameter").path("day").asText();

			WebElement yearElement = getElement(driver, yearNode);
			if (yearElement != null) {
				try {
					selectDropdownByVisibleText(driver, yearElement, year);

					if (targetDate.length() == 10) {
						if (targetDate.charAt(2) == '-' && targetDate.charAt(5) == '-') {
							delimiter = "-";
						} else if (targetDate.charAt(2) == '/' && targetDate.charAt(5) == '/') {
							delimiter = "/";
						} else if (targetDate.charAt(2) == ' ' && targetDate.charAt(5) == ' ') {
							delimiter = " ";
						}
					}

					String[] s1 = targetDate.split(delimiter);
					String targetDateDay = s1[0];

					String[] s2 = initiationDate.split(delimiter);
					String initiationDateMonth = s2[1];

					String[] s3 = targetDate.split(delimiter);
					String targetDateMonth = s3[1];

					WebElement monthElement = getElement(driver, monthNode);
					if (monthElement != null) {

						Select selectMonth = new Select(monthElement);
						List<WebElement> monthOptions = selectMonth.getOptions();

						// Create an array to store month names
						String[] monthsArray = new String[monthOptions.size()];

						int initiationIndex = -1;
						int targetIndex = -1;

						// Iterate through the options, extract the text, and find indices for
						// initiationDateMonth and targetDateMonth
						for (int i = 0; i < monthOptions.size(); i++) {
							String monthText = monthOptions.get(i).getText();
							monthsArray[i] = monthText; // Store month name in monthsArray
							System.out.println(monthsArray[i]);

							// Check if the monthText contains initiationDateMonth
							if (monthText.contains(initiationDateMonth)) {
								initiationIndex = i; // Store the index
							}

							// Check if the monthText contains targetDateMonth
							if (monthText.contains(targetDateMonth)) {
								targetIndex = i; // Store the index
							}
						}

						// Find the index of month in monthsArray
						int monthIndex = -1;
						for (int i = 0; i < monthsArray.length; i++) {
							if (monthsArray[i].contains(month)) {
								monthIndex = i;
								break;
							}
						}

						if (initiationIndex != -1 && targetIndex != -1 && monthIndex != -1
								&& initiationIndex < monthIndex && monthIndex < targetIndex) {
							System.out.println("The month falls between initiationDateMonth and targetDateMonth.");
							selectMonth.selectByVisibleText(month);
						} else {
							System.out.println(
									"The month does not fall between initiationDateMonth and targetDateMonth.");
							selectMonth.selectByIndex(targetIndex);
						}

						List<WebElement> dayElements = getElements(driver, dateNode);
						for (WebElement date : dayElements) {
							String dateText = date.getText();

							try {
								// Attempt to parse dateText into an integer
								int dateNumber = Integer.parseInt(dateText);

								if (dateNumber == Integer.parseInt(day)
										&& dateNumber < Integer.parseInt(targetDateDay)) {
									date.click();
									break;
								} else if (dateNumber == Integer.parseInt(targetDateDay)) {
									date.click();
									break;
								} else {
									System.out.println("No day found");
								}
							} catch (NumberFormatException e) {
								// Handle parsing error if dateText is not a valid integer
								System.out.println("Invalid date format: " + dateText);
							}
						}
					}
				} catch (StaleElementReferenceException e) {
					System.out.println("StaleElementReferenceException encountered. Retrying...");
					return selectDate(actionNode); // Retry the flow
				}
			}
			return "Failed to select date: Element not found.";
		} catch (Exception e) {
			e.printStackTrace();
			return "Failed: " + e.getMessage();
		}
	}

	protected static void handleAlert() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.alertIsPresent());

		driver.switchTo().alert().accept();
	}

	protected static void selectReviewApproveRadioBtn(WebElement element) {
		if (element == null) {
			System.out.println("Element is null");
			return;
		}

		if (!element.isDisplayed() || !element.isEnabled()) {
			System.out.println("Element is not interactable");
			return;
		}

		String value = element.getText().trim();

		if (value.equalsIgnoreCase("Review") || value.equalsIgnoreCase("Approve")) {
			element.click();
			System.out.println("Clicked on: " + value);
		} else {
			System.out.println("Invalid radio button label: " + value);
		}
	}

}
