package com.codegnan.controlstatements;

import java.util.Scanner;

public class AmstrongNumberCheckDowhile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);
		        int N = sc.nextInt();
		        sc.close();

		        int original = N;
		        int count = 0;
		        int temp = N;

		        // Count digits
		        while (temp != 0) {
		            temp /= 10;
		            count++;
		        }

		        int sum = 0;
		        temp = N;

		        // Using do-while loop to process each digit
		        do {
		            int digit = temp % 10;
		            sum += Math.pow(digit, count);
		            temp /= 10;
		        } while (temp > 0);

		        if (sum == original) {
		            System.out.println("Armstrong");
		        } else {
		            System.out.println("Not Armstrong");
		        }
		        sc.close();
		    }
		}

	


