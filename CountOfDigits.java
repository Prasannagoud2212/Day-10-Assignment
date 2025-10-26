package com.codegnan.controlstatements;

import java.util.Scanner;

public class CountOfDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc =  new Scanner(System.in);
		System.out.println("Enter a number");
		int num = sc.nextInt();
		int count = 0;
		while(num!=0) {
			num = num/10; //removes the last digit of the number
			count++; // increses the counter by 1 for each digit removed
			
		}
		System.out.println("The no.of digits are: " + count);
		sc.close();

	}

}
