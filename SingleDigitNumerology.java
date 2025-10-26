package com.codegnan.controlstatements;

import java.util.Scanner;

public class SingleDigitNumerology {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		       Scanner sc = new Scanner(System.in);
		        int n = sc.nextInt();
		        
		        while (n >= 10) { // Repeat until a single-digit number
		            int sum = 0;
		            
		            // Sum the digits of n
		            int temp = n;
		            while (temp > 0) {
		                sum += temp % 10;
		                temp /= 10;
		            }
		            
		            n = sum; // Update n to the sum of digits
		        }
		        
		        System.out.println(n);
		        sc.close();
		    }
		}
	


