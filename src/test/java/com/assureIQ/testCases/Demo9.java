package com.assureIQ.testCases;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Demo9 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		Map<Integer, String> map = new LinkedHashMap<Integer, String>();

		int k[] = new int[3];
		String v[] = new String[3];

		for (int i = 0; i < 3; i++) {

			k[i] = sc.nextInt();
			v[i] = sc.next();

			map.put(k[i], v[i]);
		}

		int x = sc.nextInt();
		map.remove(x);

		for (Map.Entry<Integer, String> entry : map.entrySet()) {

			System.out.println(entry.getKey() + " : " + entry.getValue());
		}

		sc.close();
	}

}
