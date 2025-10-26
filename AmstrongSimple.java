package com.codegnan.controlstatements;

import java.util.Scanner;

public class AmstrongSimple {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int num = sc.nextInt();
		int original = num;
		int sum = 0;
		while(num!=0) {
			int digit = num%10;
			sum+= digit*digit*digit;
			num= num/10;
		}
		if(sum==original) {
			System.out.println(original + "is an amstrong number");
		}else {
			System.out.println(original + "is not an amstrong number");
			sc.close();
		}

	}

}
