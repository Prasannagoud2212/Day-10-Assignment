package com.codegnan.controlstatements;

import java.util.Scanner;

public class PalindromeNumberCounterWhileLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);

		        int N = sc.nextInt(); // Input upper limit
		        int count = 0;
		        int i = 1;

		        // Loop through numbers from 1 to N
		        while (i <= N) {
		            if (isPalindrome(i)) {
		                count++;
		            }
		            i++;
		        }

		        // Output the total count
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

	


