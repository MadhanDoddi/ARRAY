package com.codegnan.arrays;

public class TwoDArray {

	public static void main(String[] args) {
		int[][] numbers = {{1,2,3}, {5,6,7},{36,12}};
		System.out.println("Length of Array : "+numbers.length);
		System.out.println("Enter the Elements of 2D");
		
		for(int i=0;i<=numbers.length;i++) {
			for(int j=0;j<numbers[i].length;j++) {
				System.out.println("length of i index"+numbers[i].length);
				System.out.println(numbers[i][j]+" ");
			}
			System.out.println();
		}
		
		System.out.println("print array elements in enhanced for loop");
		for (int[] row : numbers) {
			for(int num : row) {
				System.out.print(num + " ");
			}
			System.out.println();
		}
	}

}
