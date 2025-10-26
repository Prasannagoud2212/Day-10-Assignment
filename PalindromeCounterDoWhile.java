package com.codegnan.controlstatements;

import java.util.Scanner;

public class PalindromeCounterDoWhile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);

		        // Input: number N
		        int N = sc.nextInt();

		        int i = 1, count = 0;

		        // Do-while loop ensures at least one number is checked
		        do {
		            if (isPalindrome(i)) {
		                count++;
		            }
		            i++;
		        } while (i <= N);

		        // Output the count of palindromic numbers
		        System.out.println(count);

		        sc.close();
		    }

		    // Helper method to check if a number is palindrome
		    public static boolean isPalindrome(int num) {
		        int original = num;
		        int reversed = 0;

		        while (num > 0) {
		            int digit = num % 10;
		            reversed = reversed * 10 + digit;
		            num /= 10;
		        }

		        return original == reversed;
		    }
		}

	


