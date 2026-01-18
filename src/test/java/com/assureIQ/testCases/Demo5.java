package com.assureIQ.testCases;

import java.util.Arrays;

public class Demo5 {

//	public static int[] shiftZerosToRight(int[] a) {
//
//		if (a.length == 1) {
//			return a;
//		}
//
//		int[] newArray = new int[a.length];
//		int count = 0;
//
//		for (int i = 0; i < a.length; i++) {
//
//			if (a[i] != 0) {
//
//				newArray[count] = a[i];
//				count++;
//			}
//		}
//
//		Arrays.sort(newArray, 0, count);
//
//		return newArray;
//	}
//
//	public static void main(String[] args) {
//
//		int[] arr = { 0, 4, 2, 0, 9, 0, 6, 1, 0, 7, 5 };
//
//		System.out.println(Arrays.toString(shiftZerosToRight(arr)));
//	}

	public static int[] shiftZerosToLeft(int[] a) {

		if (a.length == 1) {
			return a;
		}

		int[] newArray = new int[a.length];
		int index = a.length - 1;

		for (int i = a.length - 1; i >= 0; i--) {
			if (a[i] != 0) {
				newArray[index] = a[i];
				index--;
			}
		}

		Arrays.sort(newArray, index + 1, newArray.length);

		return newArray;
	}

	public static void main(String[] args) {

		int[] arr = { 0, 4, 2, 0, 9, 0, 6, 1, 0, 7, 5 };

		System.out.println(Arrays.toString(shiftZerosToLeft(arr)));
	}

}
