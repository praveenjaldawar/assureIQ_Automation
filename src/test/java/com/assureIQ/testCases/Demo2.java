package com.assureIQ.testCases;

import java.util.Arrays;

public class Demo2 {

	public static void main(String[] args) {

		int[] a = { 0, 4, 2, 0, 9, 0, 6, 1, 0, 7, 5 };

//		System.out.println(Arrays.toString(moveZerosToRight(a)));

		System.out.println(Arrays.toString(moveZerosToLeft(a)));
	}

	public static int[] moveZerosToRight(int[] input) {

		if (input.length == 1) {
			return input;
		}

		int[] newArray = new int[input.length];
		int count = 0;

		for (int i = 0; i < input.length; i++) {

			if (input[i] != 0) {

				newArray[count] = input[i];
				count++;
			}
		}

		Arrays.sort(newArray, 0, count);

		return newArray;
	}

	public static int[] moveZerosToLeft(int[] input) {

		if (input.length == 1) {
			return input;
		}

		int[] newArray = new int[input.length];
		int index = input.length - 1;

		for (int i = 0; i < input.length; i++) {

			if (input[i] != 0) {

				newArray[index] = input[i];
				index--;
			}
		}

		Arrays.sort(newArray, index + 1, newArray.length);

		return newArray;
	}

}
