package com.assureIQ.testCases;

public class Demo8 {

	public static void main(String[] args) {

		int[][] arr = { 
				{1, 1, 1}, 
				{2, 2, 2}, 
				{3, 3, 3}, 
				};
		
		int rows = arr.length;
		int cols = arr[0].length;
		
		int[][] result = new int[rows][cols];
		
		for(int i=0; i<rows; i++) {
			
			for(int j=0; j<cols; j++) {
				
				result[j][i] = arr[i][j];
			}
		}
		
		for(int i=0; i<result.length; i++) {
			
			for(int j=0; j<result[i].length; j++) {
				
				System.out.print(result[i][j] + " ");
			}
			
			System.out.println(" ");
		}
	}
}
