package com.codegnan.controlstatements;

import java.util.Scanner;

public class SumUntilAmstrong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);

		        // Input: count of numbers
		        int N = sc.nextInt();

		        int sum = 0;

		        // Process N numbers
		        for (int i = 0; i < N; i++) {
		            int num = sc.nextInt();

		            // Skip zeros using continue
		            if (num == 0) {
		                continue;
		            }

		            // Check if number is an Armstrong number
		            if (isArmstrong(num)) {
		                break; // Stop summing when an Armstrong number is found
		            }

		            // Add to sum if not Armstrong and not zero
		            sum += num;
		        }

		        // Output the result
		        System.out.println(sum);

		        sc.close();
		    }

		    // Method to check if a number is Armstrong
		    public static boolean isArmstrong(int num) {
		        int original = num;
		        int digits = 0;
		        int sum = 0;

		        // Count digits
		        int temp = num;
		        while (temp > 0) {
		            digits++;
		            temp /= 10;
		        }

		        // Calculate sum of digits raised to the power of digits
		        temp = num;
		        while (temp > 0) {
		            int digit = temp % 10;
		            sum += Math.pow(digit, digits);
		            temp /= 10;
		        }

		        return sum == original;
		    }
		}
		        
		    
		    
		

	


