package com.assureIQ.utils;

import com.assureIQ.base.TestBase;

public class PropertiesLoader {

	/**
	 * Retrieve a property value by key.
	 *
	 * @param key the key to look for in the properties file
	 * @return the value associated with the key, or null if the key is not found
	 */
	public static String getProperty(String key) {
		return TestBase.prop.getProperty(key);
	}

	/**
	 * Replace placeholders in a given string with values from the properties file.
	 *
	 * @param input the string potentially containing placeholders
	 * @return the resolved string with placeholders replaced
	 */
	public static String resolvePlaceholders(String input) {
		if (input == null || !input.contains("${")) {
			return input;
		}

		String resolved = input;
		int startIndex;
		while ((startIndex = resolved.indexOf("${")) != -1) {
			int endIndex = resolved.indexOf("}", startIndex);
			if (endIndex == -1) {
				break; // No closing brace for the placeholder
			}

			String placeholder = resolved.substring(startIndex + 2, endIndex);
			String replacement = TestBase.prop.getProperty(placeholder);

			if (replacement != null) {
				resolved = resolved.replace("${" + placeholder + "}", replacement);
			} else {
				System.err.println("No value found for placeholder: " + placeholder);
				break; // Placeholder remains unresolved
			}
		}

		return resolved;
	}
}
