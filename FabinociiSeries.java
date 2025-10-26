package com.codegnan.controlstatements;

public class FabinociiSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 0, b = 1; 
		int count = 10;
		int i = 1;
		System.out.println("Fabionacci Series");
		while (i<=count) {
			System.out.println(a + " ");
			int next = a + b;
			a = b;
			b = next;
			i++;
		}
		
		

	}

}
