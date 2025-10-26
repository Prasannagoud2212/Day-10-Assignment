package com.codegnan.controlstatements;

import java.util.Scanner;

public class LongestIncreasingSubsequence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		       Scanner sc = new Scanner(System.in);
		         // Read number of days
		        int n = sc.nextInt();
		        int[] prices = new int[n];
		        
		        // Read stock prices
		        for (int i = 0; i < n; i++) {
		            prices[i] = sc.nextInt();
		        }
		        
		        int maxLength = 1; // Minimum length is 1
		        int currentLength = 1;
		        
		        // Loop through prices to find longest increasing consecutive subsequence
		        for (int i = 1; i < n; i++) {
		            if (prices[i] > prices[i - 1]) {
		                currentLength++;
		            } else {
		                currentLength = 1; // Reset if not increasing
		            }
		            
		            if (currentLength > maxLength) {
		                maxLength = currentLength;
		            }
		        }
		        
		        // Output the result
		        System.out.println(maxLength);
		        
		        sc.close();
		    }
		}

	


