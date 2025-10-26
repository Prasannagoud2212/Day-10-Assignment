package com.codegnan.controlstatements;

import java.util.Scanner;

public class ReverseofNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the numbers");
		int num=sc.nextInt();
		int rev = 0;
		while(num!=0) {
			int digit = num%10;
			rev = rev*10+digit;
			num = num/10;
		}
		System.out.println("Reversed Number:" +rev);
		sc.close();
			
		}

	}


