package com.codegnan.controlstatements;

import java.util.Scanner;

public class SmallestPowerFinder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);
		        int N = sc.nextInt();
		        int K = sc.nextInt();
		        
		        int power = 1;
		        int i = 1;
		        
		        while (power < N) {
		            power *= K; // Compute next power
		            i++;
		        }
		        
		        System.out.println(i);
		        sc.close();
		        
		    }
		}

	


