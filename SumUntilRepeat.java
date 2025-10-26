package com.codegnan.controlstatements;

import java.util.Scanner;

public class SumUntilRepeat {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);
		        int[] seen = new int[1001]; // Array to track numbers 0–1000
		        int sum = 0;
		        int num;
		        
		        while (true) {
		            num = sc.nextInt();
		            if (num == 0) break; // Stop input if 0
		            
		            sum += num;
		            
		            if (seen[num] > 0) {
		                break; // Stop if number already seen
		            } else {
		                seen[num] = 1; // Mark number as seen
		            }
		        }
		        
		        System.out.println(sum);
		        sc.close();
		    }
		}
		    
		
	


