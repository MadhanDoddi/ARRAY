package com.codegnan.arrays;
import java.util.Scanner;
public class RowSumInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the row Elements");
		int rows = scanner.nextInt();
		System.out.println("Enter the column Elements");
		int columns = scanner.nextInt();
		int[][] matrix = new int [rows][columns];
		System.out.println("Enter the Elements from end user");
		for(int i=0;i<=rows;i++) {
			for(int j=0;j<columns;j++) {
				 matrix[i][j]= scanner.nextInt();		
				}
			}
		System.out.println("The matrix is : ");
		for(int i=0;i<rows;i++) {
			for(int j=0;j<columns;j++) {
				System.out.print(matrix[i][j]+" ");
			}
			System.out.println();
		}
		System.out.println("Sum of the Rows");
		for(int i=0;i<rows;i++) {
			int sum = 0;
			for(int j=0;j<columns;j++) {
				sum += matrix[i][j];
			}
			System.out.println("sum of rows "+(i+1)+"is"+ sum+"");
		}

		System.out.println("Sum of the columns");
		for(int j=0;j<columns;j++) {
			int add = 0;
			for(int i=0;i<rows;i++) {
				add += matrix[i][j];
			}
			System.out.println("Sum of columns : "+(j+1)+" is "+ add+" ");
		}

		}
	}

