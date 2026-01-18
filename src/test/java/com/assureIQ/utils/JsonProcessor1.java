package com.assureIQ.utils;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.assureIQ.base.TestBase;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class JsonProcessor1 extends TestBase {

	private static boolean isLoggedOut = false;

	public static Object[][] readJsonDataFromFile(String filePath, String jsonObj) {
		List<Object[]> results = new ArrayList<>();

		try {
			// Read and parse the JSON file
			JsonNode rootNode = new ObjectMapper().readTree(new File(filePath));
			JsonNode targetNode = rootNode.path(jsonObj);

			// Resolve placeholders in the JSON
			resolvePlaceholders(targetNode);

			// Process nodes recursively
			processJsonNode(targetNode, results);
		} catch (IOException e) {
			e.printStackTrace();
			results.add(new Object[] { "Error", "File read error: " + e.getMessage() });
		}

		return results.toArray(new Object[0][]);
	}

//	private static void processJsonNode(JsonNode node, List<Object[]> results) {
//		if (node.isArray()) {
//			for (JsonNode childNode : node) {
//				processJsonNode(childNode, results);
//			}
//		} else if (node.isObject()) {
//			// Process the current node
//			processActionNode(node, results);
//
//			// Check for nested objects
//			Iterator<String> fieldNames = node.fieldNames();
//			while (fieldNames.hasNext()) {
//				String fieldName = fieldNames.next();
//				JsonNode childNode = node.get(fieldName);
//				if (childNode.isContainerNode()) {
//					processJsonNode(childNode, results); // Recursively process nested objects/arrays
//				}
//			}
//		} else {
//			// Handle leaf nodes or unexpected formats if necessary
//			results.add(new Object[] { "Warning", "Unexpected JSON structure: " + node.toString() });
//		}
//	}

	private static void processJsonNode(JsonNode node, List<Object[]> results) {

		if (isLoggedOut) {
			System.out.println("User is logged out. Skipping further action processing.");
			return; // Exit the method if the user is logged out
		}

		if (node.isArray()) {
			for (JsonNode childNode : node) {
				processJsonNode(childNode, results);
			}
		} else if (node.isObject()) {
			// Process the current node
			processActionNode(node, results);
		} else {
			// Handle leaf nodes or unexpected formats if necessary
			results.add(new Object[] { "Warning", "Unexpected JSON structure: " + node.toString() });
		}
	}

	private static void processActionNode(JsonNode actionNode, List<Object[]> results) {
		try {
			// Extract method name
			String methodName = actionNode.path("methodname").asText();
			if (methodName.isEmpty()) {
				results.add(new Object[] { "Error", "Missing 'methodname' in node: " + actionNode.toString() });
				return;
			}

			// Log method being processed
			System.out.println("Processing method: " + methodName);

			// Extract parameters
			JsonNode parameterNode = actionNode.path("parameter");
			if (!parameterNode.isMissingNode() && parameterNode.isObject()) {
				System.out.println("Parameters found: " + parameterNode.toString());
				processParameters(parameterNode);
			} else {
				System.out.println("No parameters found for method: " + methodName);
			}

			// Execute the action and record the result
//			ActionStrategy action = ActionHandler.getActionStrategy(methodName);
//			String result = action.execute(actionNode, driver);
			String result = ActionHandler.execute(methodName, driver, actionNode);
			results.add(new Object[] { methodName, result });
		} catch (Exception e) {
			// Log and record error
			results.add(new Object[] { "Error", "Failed to process node: " + e.getMessage() });
			e.printStackTrace();
		}
	}

	private static void processParameters(JsonNode parameterNode) {
		Iterator<String> fieldNames = parameterNode.fieldNames();
		while (fieldNames.hasNext()) {
			String fieldName = fieldNames.next();
			JsonNode fieldNode = parameterNode.get(fieldName);

			if (fieldNode.isObject()) {
				// Recursively process nested objects
				System.out.println("Processing nested parameter: " + fieldName);
				processParameters(fieldNode);
			} else {
				// Process leaf nodes
				System.out.println("Parameter - " + fieldName + ": " + fieldNode.toString());
			}
		}
	}

	private static void resolvePlaceholders(JsonNode actionNode) {
		if (actionNode.isObject()) {
			processObjectNode((ObjectNode) actionNode);
		} else if (actionNode.isArray()) {
			processArrayNode(actionNode);
		}
	}

	private static void processObjectNode(ObjectNode objectNode) {
		objectNode.fields().forEachRemaining(entry -> {
			JsonNode childNode = entry.getValue();
			String fieldName = entry.getKey();

			if (childNode.isTextual() && isPlaceholder(childNode.asText())) {
				String resolvedValue = PropertiesLoader.resolvePlaceholders(childNode.asText());
				objectNode.put(fieldName, resolvedValue);
			} else if (childNode.isObject() || childNode.isArray()) {
				resolvePlaceholders(childNode);
			}
		});
	}

	private static void processArrayNode(JsonNode arrayNode) {
		for (JsonNode item : arrayNode) {
			resolvePlaceholders(item);
		}
	}

	private static boolean isPlaceholder(String text) {
		return text.startsWith("${") && text.endsWith("}");
	}

}
