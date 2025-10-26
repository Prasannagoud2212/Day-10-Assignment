package com.codegnan.controlstatements;

import java.util.Scanner;

public class CollatzSequenceLength {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		       Scanner sc = new Scanner(System.in);
		        int n = sc.nextInt();
		        int count = 1; // Include starting number
		        
		        long num = n; // Use long to avoid overflow for large n
		        
		        while (num != 1) {
		            if (num % 2 == 0) {
		                num = num / 2;
		            } else {
		                num = num * 3 + 1;
		            }
		            count++;
		        }
		        
		        System.out.println(count);
		        sc.close();
		       
		    }
		}

	


