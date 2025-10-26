package com.codegnan.controlstatements;

import java.util.Scanner;

public class ProductNonComposite {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);

		        // Input: count of numbers
		        int N = sc.nextInt();

		        long product = 1; // Use long to handle large results

		        // Process N numbers
		        for (int i = 0; i < N; i++) {
		            int num = sc.nextInt();

		            // Stop when zero encountered
		            if (num == 0) {
		                break;
		            }

		            // Skip composite numbers
		            if (isComposite(num)) {
		                continue;
		            }

		            // Multiply non-composite numbers (1 and primes)
		            product *= num;
		        }

		        // Output final product
		        System.out.println(product);

		        sc.close();
		    }

		    // Method to check if a number is composite
		    public static boolean isComposite(int num) {
		        if (num <= 1) {
		            return false; // 1 and numbers <= 1 are non-composite
		        }

		        // Check divisibility (for composites)
		        for (int i = 2; i <= Math.sqrt(num); i++) {
		            if (num % i == 0) {
		                return true; // Composite number
		            }
		        }

		        return false; // Prime number (non-composite)
		    }
		}

	

