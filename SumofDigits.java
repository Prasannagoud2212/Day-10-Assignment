package com.codegnan.controlstatements;

import java.util.Scanner;

public class SumofDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int num = sc.nextInt();
		int sum = 0;
		while(num!=0) {
			int digit = num%10; //to get the last number
			sum = sum+digit;    //add digit to the sum
			num = num/10; 
		    }                    //to remove the last number
			System.out.println("Sum of digits = " +sum);
			sc.close();
			
		}

	}


