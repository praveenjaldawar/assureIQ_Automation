package com.assureIQ.testCases;

public class Demo7 {

	public static void main(String[] args) {

//		String input = "tomorrow";
//
//		StringBuilder result = new StringBuilder();
//
//		for (int i = 0; i < input.length(); i++) {
//
//			char currentChar = input.charAt(i);
//			boolean b = false;
//
//			for (int j = 0; j < i; j++) {
//
//				if (currentChar == input.charAt(j)) {
//
//					b = true;
//				}
//			}
//
//			if (!b) {
//				result.append(input.charAt(i));
//			}
//		}
//
//		System.out.println("Remove duplicates: " + result.toString());

//		String input = "My name is Praveen Jaldawar";
//		
//		String[] words = input.split("\\s");
//		
//		StringBuilder result = new StringBuilder();
//		
//		for(String word : words) {
////			StringBuilder sb = new StringBuilder(word);
////			
////			result.append(sb.reverse()).append(" ");
//			
//			result.append(new StringBuilder(word).reverse()).append(" ");
//		}
//		
//		System.out.println("Reverse of a each word: "+ result.toString().trim());

		String input = "My name is Praveen Jaldawar";

		String[] words = input.split("\\s");
		String result = "";

		for (int i = 0; i < words.length; i++) {
			
			String word = words[i];
			
			for(int j=word.length()-1; j>=0; j--) {
				
				result += word.charAt(j);
			}
			
			result += " ";
		}
		
		System.out.println("Reverse of a each word: "+ result);
	}

}
