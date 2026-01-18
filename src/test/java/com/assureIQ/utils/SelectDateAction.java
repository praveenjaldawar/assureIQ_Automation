package com.assureIQ.utils;

import org.openqa.selenium.WebDriver;

import com.fasterxml.jackson.databind.JsonNode;

public class SelectDateAction implements ActionStrategy {

	@Override
	public String execute(JsonNode actionNode, WebDriver driver) {

		return ActionUtils.selectDate(actionNode);
	}

//	@Override
//	public String execute(JsonNode actionNode, WebDriver driver) {
//		try {
//			JsonNode yearNode = actionNode.path("parameter").path("yearNode");
//			JsonNode monthNode = actionNode.path("parameter").path("monthNode");
//			JsonNode dateNode = actionNode.path("parameter").path("dateNode");
//
//			String year = actionNode.path("parameter").path("year").asText();
//			String month = actionNode.path("parameter").path("month").asText();
//			String day = actionNode.path("parameter").path("day").asText();
//
//			WebElement yearElement = getElement(driver, yearNode);
//			if (yearElement != null) {
//				try {
//					selectDropdownByVisibleText(driver, yearElement, year);
//					// Re-fetch the month element after selecting the year
//					WebElement monthElement = getElement(driver, monthNode);
//					if (monthElement != null) {
//						selectDropdownByVisibleText(driver, monthElement, month);
//						// Re-fetch the day element after selecting the month
//						List<WebElement> dayElements = getElements(driver, dateNode);
//
//						// Date Selection
//						for (WebElement date : dayElements) {
//							String dateText = date.getText();
//							if (dateText.equals(day)) {
//								// Get the class attribute of the WebElement
//								String classAttribute = date.getAttribute("class");
//								System.out.println(classAttribute);
//
//								// Check if the class contains "offline"
//								if (!classAttribute.equals("off available")) {
//									date.click(); // Click the date if it's not "offline"
//									break;
//								} else {
//									System.out.println("The date is offline and cannot be selected: " + dateText);
//								}
//							}
//						}
//					}
//				} catch (StaleElementReferenceException e) {
//					System.out.println("StaleElementReferenceException encountered. Retrying...");
//					return execute(actionNode, driver); // Retry the entire flow
//				}
//			}
//			return "Successfully selected date: " + day + "/" + month + "/" + year;
//		} catch (Exception e) {
//			e.printStackTrace();
//			return "Failed: " + e.getMessage();
//		}
//	}
//
//	private WebElement getElement(WebDriver driver, JsonNode elementNode) {
//		String locatorType = elementNode.path("locatorType").asText();
//		String locatorValue = elementNode.path("locatorValue").asText();
//		try {
//			By locator = null;
//			switch (locatorType.toLowerCase()) {
//			case "id":
//				locator = By.id(locatorValue);
//				break;
//			case "name":
//				locator = By.name(locatorValue);
//				break;
//			case "xpath":
//				locator = By.xpath(locatorValue);
//				break;
//			case "css":
//				locator = By.cssSelector(locatorValue);
//				break;
//			case "class":
//				locator = By.className(locatorValue);
//				break;
//			case "tag":
//				locator = By.tagName(locatorValue);
//				break;
//			case "linktext":
//				locator = By.linkText(locatorValue);
//				break;
//			case "partiallinktext":
//				locator = By.partialLinkText(locatorValue);
//				break;
//			default:
//				System.err.println("Invalid locator type: " + locatorType);
//				return null;
//			}
//			return waitForElement(driver, locator, 10); // Use explicit wait
//		} catch (NoSuchElementException e) {
//			System.err.println("Element not found using " + locatorType + " with value: " + locatorValue);
//			return null;
//		}
//	}
//
//	private List<WebElement> getElements(WebDriver driver, JsonNode elementNode) {
//
//		String locatorType = elementNode.path("locatorType").asText();
//		String locatorValue = elementNode.path("locatorValue").asText();
//		try {
//			By locator = null;
//			switch (locatorType.toLowerCase()) {
//			case "id":
//				locator = By.id(locatorValue);
//				break;
//			case "name":
//				locator = By.name(locatorValue);
//				break;
//			case "xpath":
//				locator = By.xpath(locatorValue);
//				break;
//			case "css":
//				locator = By.cssSelector(locatorValue);
//				break;
//			case "class":
//				locator = By.className(locatorValue);
//				break;
//			case "tag":
//				locator = By.tagName(locatorValue);
//				break;
//			case "linktext":
//				locator = By.linkText(locatorValue);
//				break;
//			case "partiallinktext":
//				locator = By.partialLinkText(locatorValue);
//				break;
//			default:
//				System.err.println("Invalid locator type: " + locatorType);
//				return null;
//			}
//			return waitForElements(driver, locator, 10); // Use explicit wait
//		} catch (NoSuchElementException e) {
//			System.err.println("Elements not found using " + locatorType + " with value: " + locatorValue);
//			return null;
//		}
//	}
//
//	private WebElement waitForElement(WebDriver driver, By locator, int timeoutSeconds) {
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
//		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
//	}
//
//	private List<WebElement> waitForElements(WebDriver driver, By locator, int timeoutInSeconds) {
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
//		return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
//	}
//
//	public static void selectDropdownByVisibleText(WebDriver driver, WebElement element, String option) {
//		try {
//			Select select = new Select(element);
//			String selectedText = select.getFirstSelectedOption().getText();
//			System.out.println(selectedText);
//
//			if (!selectedText.equals(option)) {
//				select.selectByVisibleText(option);
//				TestUtil.shortWait();
//			}
//		} catch (NoSuchElementException e) {
//			e.printStackTrace();
//		}
//	}
}
