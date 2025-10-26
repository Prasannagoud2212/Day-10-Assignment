package com.codegnan.controlstatements;

import java.util.Scanner;

public class TableMultiplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int num = sc.nextInt();
		int i = 1;
		while (i <= 10) {
			System.out.println(num + "X" + i + " = " + (num * i));
			i++;
			sc.close();
		}

	}

}
