package com.codegnan.controlstatements;

import java.util.Scanner;

public class FactorialofNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int num = sc.nextInt();
		long factorial = 1;
		int i = 1;
		while(i<=num) {
			factorial = factorial*i;
			i++;
		}
		System.out.println("The factroial of a number" + factorial);
		sc.close();
			
		}
		

	}


