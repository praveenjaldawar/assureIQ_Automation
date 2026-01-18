package com.assureIQ.testCases;

public class Demo3 {

	public static void main(String[] args) {

		String input = "Akash Kumar Hooda";

		String[] words = input.split("\\s");

		String shortName = "";

//		for (int i = 0; i < words.length - 1; i++) {
//
//			shortName += words[i].charAt(0) + ". ";
//		}
//
//		shortName += words[words.length - 1];

		for (int i = 0; i < words.length; i++) {

			shortName += words[i].charAt(0) + ". ";
		}

		System.out.println("Short Name is: " + shortName);
	}

}
