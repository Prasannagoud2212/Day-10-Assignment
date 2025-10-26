package com.codegnan.controlstatements;

import java.util.Scanner;

public class TriangularNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);
		        int N = sc.nextInt();
		        
		        int i = 1; // Counter for natural numbers
		        int triangular = 1; // First triangular number
		        
		        while (triangular <= N) {
		            System.out.print(triangular);
		            
		            i++;
		            triangular = i * (i + 1) / 2; // Next triangular number
		            
		            if (triangular <= N) {
		                System.out.print(" "); // Print space if next number is valid
		            }
		        }
		        
		        sc.close();
		    }
		}