package com.assureIQ.utils;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.assureIQ.base.TestBase;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class JsonProcessor extends TestBase {

	public static boolean isLoggedOut = false;

	public static Object[][] readJsonDataFromFile(String filePath, String jsonObj) {
		List<Object[]> results = new ArrayList<>();

		try {
			// Enable comment support in JSON
			ObjectMapper mapper = new ObjectMapper();
			mapper.configure(JsonParser.Feature.ALLOW_COMMENTS, true); // <-- key config

			// Parse the JSON
			JsonNode rootNode = mapper.readTree(new File(filePath));
			JsonNode targetNode = rootNode.path(jsonObj);

			// Resolve any placeholders
			resolvePlaceholders(targetNode);

			// Process all nodes
			processJsonNode(targetNode, results);

		} catch (IOException e) {
			e.printStackTrace();
			results.add(new Object[] { "Error", "File read error: " + e.getMessage() });
		}

		return results.toArray(new Object[0][]);
	}

	private static void processJsonNode(JsonNode node, List<Object[]> results) {
		if (isLoggedOut) {
			System.out.println("User is logged out. Skipping further action processing.");
			return;
		}

		if (node.isArray()) {
			for (JsonNode childNode : node) {
				processJsonNode(childNode, results);
			}
		} else if (node.isObject()) {
			processActionNode(node, results);
		} else {
			results.add(new Object[] { "Warning", "Unexpected JSON structure: " + node.toString() });
		}
	}

	private static void processActionNode(JsonNode actionNode, List<Object[]> results) {
		try {
			// Optional: handle developer comments from "comment" key
			String comment = actionNode.path("comment").asText();
			if (!comment.isEmpty()) {
				System.out.println("👉 Comment: " + comment);
			}

			// Extract and log method name
			String methodName = actionNode.path("methodname").asText();
			if (methodName.isEmpty()) {
				results.add(new Object[] { "Error", "Missing 'methodname' in node: " + actionNode.toString() });
				return;
			}

			System.out.println("▶️ Processing method: " + methodName);

			// Extract parameters
			JsonNode parameterNode = actionNode.path("parameter");
			if (!parameterNode.isMissingNode() && parameterNode.isObject()) {
				System.out.println("🧾 Parameters found: " + parameterNode.toString());
				processParameters(parameterNode);
			} else {
				System.out.println("⚠️ No parameters found for method: " + methodName);
			}

			// Execute the action (simulate or connect with ActionHandler)
			String result = ActionHandler.execute(methodName, driver, actionNode);
			results.add(new Object[] { methodName, result });

		} catch (Exception e) {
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
				System.out.println("🔁 Processing nested parameter: " + fieldName);
				processParameters(fieldNode);
			} else {
				System.out.println("✅ Parameter - " + fieldName + ": " + fieldNode.toString());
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
