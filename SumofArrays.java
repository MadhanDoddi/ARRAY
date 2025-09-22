package com.codegnan.arrays;

public class SumofArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] numbers = {4, 6, 4, 2, 25};
		System.out.print("Length of Array: "+numbers.length);
		int count = 0;
		for(int i=0;i<numbers.length;i++) {
				count +=numbers[i];
			//count -=numbers[i];	
		}
		System.out.println();
		System.out.println("Sum of Array of Numbers : "+ count );
	}
}


