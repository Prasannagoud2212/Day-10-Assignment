package com.codegnan.controlstatements;

import java.util.Scanner;

public class SumUntilPerfect {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);

		        // Input: number count
		        int N = sc.nextInt();

		        int sum = 0; // To store sum of valid numbers

		        // Loop through N numbers
		        for (int i = 0; i < N; i++) {
		            int num = sc.nextInt();

		            // Skip negative numbers
		            if (num < 0) {
		                continue;
		            }

		            // Check if number is perfect
		            if (isPerfect(num)) {
		                break; // Stop summing when perfect number is found
		            }

		            // Add valid (non-negative, non-perfect) numbers
		            sum += num;
		        }

		        // Output final sum
		        System.out.println(sum);

		        sc.close();
		    }

		    // Helper method to check if a number is perfect
		    public static boolean isPerfect(int num) {
		        if (num <= 1) return false; // 1 and negatives are not perfect

		        int sum = 0;
		        for (int i = 1; i <= num / 2; i++) {
		            if (num % i == 0) {
		                sum += i;
		            }
		        }

		        return sum == num;
		    }
		}

	


