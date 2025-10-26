package com.codegnan.controlstatements;

import java.util.Scanner;

public class NumberPalGamePalindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);

		        // Input number from user
		        int num = sc.nextInt();
		        int original = num;
		        int reversed = 0;

		        // Reverse the number
		        while (num > 0) {
		            int digit = num % 10;
		            reversed = reversed * 10 + digit;
		            num /= 10;
		        }

		        // Check if palindrome
		        if (original == reversed) {
		            System.out.println("Palindrome");
		        } else {
		            System.out.println("Not Palindrome");
		        }

		        sc.close();
		    }
		}

	


