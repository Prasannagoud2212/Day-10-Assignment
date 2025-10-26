package com.codegnan.controlstatements;

import java.util.Scanner;

public class PrimeFinder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  Scanner sc = new Scanner(System.in);
		         int n = sc.nextInt();
		        boolean first = true; // To handle spacing
		        
		        for (int i = 2; i <= n; i++) {
		            if (isPrime(i)) {
		                if (!first) {
		                    System.out.print(" ");
		                }
		                System.out.print(i);
		                first = false;
		            }
		        }
		        
		        sc.close();
		    }
		    
		    public static boolean isPrime(int num) {
		        if (num <= 1) return false;
		        for (int i = 2; i <= Math.sqrt(num); i++) {
		            if (num % i == 0) return false;
		        }
		        return true;
		    }
		}

	


