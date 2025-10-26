package com.codegnan.controlstatements;

import java.util.Scanner;

public class LCMDowhile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);
		        int A = sc.nextInt();
		        int B = sc.nextInt();

		        int lcm; // Variable to store LCM

		        // Start with the greater of the two numbers
		        lcm = (A > B) ? A : B;

		        // Use do-while loop to find LCM
		        do {
		            if (lcm % A == 0 && lcm % B == 0) {
		                break; // Found LCM
		            }
		            lcm++;
		        } while (true);

		        // Output the LCM
		        System.out.println(lcm);

		        sc.close();
		    }
		}

	


