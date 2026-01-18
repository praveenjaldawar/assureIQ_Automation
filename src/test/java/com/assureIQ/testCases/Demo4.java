package com.assureIQ.testCases;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class Demo4 {

	public static void main(String[] args) {

//		int[] num = new int[] { 2, 0, 1, 3, 0, 0, 5, 4 };
//
//		Set<Integer> uniqueSet = new LinkedHashSet<Integer>();
//
//		for (int n : num) {
//			uniqueSet.add(n);
//		}
//
//		System.out.println("After removing duplicate elements: ");
//
//		int[] result = new int[uniqueSet.size()];
//		int i = 0;
//
//		for (int n : uniqueSet) {
//			result[i++] = n;
//		}
//
//		System.out.println("Result is: " + Arrays.toString(result));

//		String input = "tomorrow";
//
//		char targetChar = 'o';
//
//		char replaceChar = '$';
//
//		StringBuilder result = new StringBuilder();
//		int count = 0;
//
//		for (char c : input.toCharArray()) {
//			if (c == targetChar) {
//				count++;
//				for (int i = 0; i < count; i++) {
//					result.append(replaceChar);
//				}
//			} else {
//				result.append(c);
//			}
//		}
//
//		System.out.println("Modified string: " + result.toString());

		int[] num = new int[] { 2, 0, 1, 3, 0, 0, 5, 4 };
		int temp = 0;
		boolean swapped;

		for (int i = 1; i < num.length; i++) {
			swapped = false;
			for (int j = 0; j < num.length - i; j++) {
				if (num[j] > num[j + 1]) {
					temp = num[j];
					num[j] = num[j + 1];
					num[j + 1] = temp;
					swapped = true;
				}
			}

			if (!swapped) {
				break;
			}
		}

		System.out.println(Arrays.toString(num));

	}

}
