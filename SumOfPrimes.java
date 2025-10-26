package com.codegnan.controlstatements;

import java.util.Scanner;

public class SumOfPrimes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		       Scanner sc = new Scanner(System.in);

		        // Input: upper limit N
		        int N = sc.nextInt();
		        int sum = 0;

		        // Loop through numbers from 2 to N
		        for (int i = 2; i <= N; i++) {
		            if (isPrime(i)) {
		                sum += i; // Add prime to sum
		            }
		        }

		        // Output the total sum of primes
		        System.out.println(sum);

		        sc.close();
		    }

		    // Helper method to check if a number is prime
		    public static boolean isPrime(int num) {
		        if (num < 2) return false;

		        for (int i = 2; i * i <= num; i++) {
		            if (num % i == 0) return false;
		        }
		        return true;
		    }
		}

	


