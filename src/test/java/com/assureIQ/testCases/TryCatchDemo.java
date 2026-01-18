package com.assureIQ.testCases;

public class TryCatchDemo {

	public static void main(String[] args) {
		
		try {
			int a = 10/0;
			System.out.println(a);
        }  catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Null error");
        }

	}

}
