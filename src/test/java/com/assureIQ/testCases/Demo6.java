package com.assureIQ.testCases;

public class Demo6 {

	public static void main(String[] args) {

//		String input = "Praveen working in Caliber";
//
//		String[] words = input.split("\\s");
//
//		String reversed = "";
//
//		for (int i = 0; i < words.length; i++) {
//
//			String currentWord = words[i];
//
//			for (int j = currentWord.length() - 1; j >= 0; j--) {
//
//				reversed += currentWord.charAt(j);
//			}
//
//			if (i != words.length - 1) {
//				reversed += " ";
//			}
//		}
//
//		System.out.println("Reversed of a string: " + reversed);

//		String input = "Praveen working in Caliber";
//
//		String[] words = input.split("\\s");
//
//		StringBuilder reversed = new StringBuilder();
//
//		for (int i = 0; i < words.length; i++) {
//
//			reversed.append(new StringBuilder(words[i]).reverse());
//
//			if (i != words.length - 1) {
//				reversed.append(" ");
//			}
//		}
//
//		System.out.println("Reversed of a string: " + reversed.toString());

		String input = "Praveen working in Caliber";

		String[] words = input.split("\\s");

		String reversed = "";

		for (int i = 0; i < words.length; i++) {
			String currentWord = new StringBuilder(words[i]).reverse().toString();

			reversed += currentWord;

			if (i != words.length - 1) {
				reversed += " ";
			}
		}

		System.out.println("Reversed of a string: " + reversed);
	}

}
