package com.codegnan.controlstatements;

import java.util.Scanner;

public class GenerateSquares {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);
		        int N = sc.nextInt();
		        int M = sc.nextInt();

		        int i = 1;      // Start from 1
		        int count = 0;  // To track how many squares are printed

		        do {
		            int square = i * i; // Calculate square

		            if (square > N || count >= M) {
		                break; // Stop if square exceeds limit or count reaches M
		            }

		            System.out.print(square + " ");
		            count++;
		            i++;

		        } while (true); // Continue until break condition met

		        sc.close();
		    }
		}

	


