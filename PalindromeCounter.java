package com.codegnan.controlstatements;

import java.util.Scanner;

public class PalindromeCounter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int upperLimit = sc.nextInt();
		int currentNumber=1;//iterate from 1 to n
		int palindromeCount=0;//counter to store number of palindromes.
		while(currentNumber<=upperLimit) {
		int originalNumber=currentNumber;//keep the original Number.
		int numberToReverse=originalNumber;//temparay variable for reversing.
		int reversedNumber=0;//store reversed number.
			
			while(numberToReverse>0) {
				int lastDigit=numberToReverse%10;//track the last digit
				reversedNumber=reversedNumber*10+lastDigit;//append the digit
				numberToReverse=numberToReverse/10;//remove last digit
			}
			if(originalNumber==reversedNumber) {
				palindromeCount++;//increment the count if palindrome.
			}
			currentNumber++;//move to next Number.
			System.out.println(palindromeCount);
			sc.close();
		}
		

	}

}
