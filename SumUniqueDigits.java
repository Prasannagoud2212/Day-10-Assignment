package com.codegnan.controlstatements;

import java.util.Scanner;

public class SumUniqueDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);

		        // Input: number count
		        int N = sc.nextInt();
		        int sum = 0;

		        // Process N numbers
		        for (int i = 0; i < N; i++) {
		            int num = sc.nextInt();

		            // Stop when a negative number is encountered
		            if (num < 0) {
		                break;
		            }

		            // Skip numbers with repeated digits
		            if (!hasUniqueDigits(num)) {
		                continue;
		            }

		            // Add valid (unique-digit) numbers
		            sum += num;
		        }

		        // Output the total sum
		        System.out.println(sum);

		        sc.close();
		    }

		    // Helper method to check if a number has all unique digits
		    public static boolean hasUniqueDigits(int num) {
		        boolean[] seen = new boolean[10]; // for digits 0–9
		        num = Math.abs(num);

		        while (num > 0) {
		            int digit = num % 10;
		            if (seen[digit]) {
		                return false; // repeated digit found
		            }
		            seen[digit] = true;
		            num /= 10;
		        }

		        return true; // all digits unique
		    }
		}

	


