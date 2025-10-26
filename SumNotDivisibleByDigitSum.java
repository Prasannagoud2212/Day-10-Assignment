package com.codegnan.controlstatements;

import java.util.Scanner;

public class SumNotDivisibleByDigitSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);

		        // Input: number count
		        int N = sc.nextInt();
		        int sum = 0;

		        // Process N numbers
		        for (int i = 0; i < N; i++) {
		            int num = sc.nextInt();

		            // Stop when zero encountered
		            if (num == 0) {
		                break;
		            }

		            // Calculate digit sum
		            int digitSum = getDigitSum(num);

		            // Skip if divisible by digit sum
		            if (digitSum != 0 && num % digitSum == 0) {
		                continue;
		            }

		            // Otherwise add to total sum
		            sum += num;
		        }

		        // Output final result
		        System.out.println(sum);

		        sc.close();
		    }

		    // Helper method to compute digit sum
		    public static int getDigitSum(int num) {
		        num = Math.abs(num); // Handle negatives safely
		        int sum = 0;
		        while (num > 0) {
		            sum += num % 10;
		            num /= 10;
		        }
		        return sum;
		    }
		}

	


