package p1;

import java.util.Arrays;
import java.util.Scanner;

public class App {
	
	 static Scanner sc = new Scanner(System.in);
	
	public static String[][] setValueX(String arr[][]) {
		int num[][] = new int[3][3];
		System.out.println("Enter player 1  'X at");
		System.out.println("1  2  3");
		System.out.println("4  5  6");
		System.out.println("7  8  9");
		
		int n=sc.nextInt();
		
		int ii=0;
		int jj=0;
		
		for(int i=0;i<num.length;i++) {
			for(int j=0;j<num[i].length;j++) {
				if (num[i][j]==n) {
					ii=i;
					jj=j;
					
				}
			}
		}
		
		System.out.println(ii+" "+jj);
		
		arr[ii][jj]="X";
		
		return arr;
		
		
	}

	public static String[][] setValueY(String arr[][]) {
		int num[][] = new int[3][3];
		System.out.println("Enter player 2  'O' at");
		System.out.println("1  2  3");
		System.out.println("4  5  6");
		System.out.println("7  8  9");
		
		int n=sc.nextInt();
		
		int ii=0;
		int jj=0;
		
		for(int i=0;i<num.length;i++) {
			for(int j=0;j<num[i].length;j++) {
				if (num[i][j]==n) {
					ii=i;
					jj=j;
					
				}
			}
		}
		
		System.out.println(ii+" "+jj);
		
		arr[ii][jj]="O";
		
		return arr;
		
		
	}
	
	public static void printarr(String arr[][]){
		
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				System.out.print(arr[i][j]+"  ");
			}
			System.out.println();
		}
		
	}
	
	public static void main(String[] args) {
		
		String arr[][] = new String[3][3];
		
		for (String[] row : arr) {
		    java.util.Arrays.fill(row, "-"); // Fills every cell with 5
		}

		
		
		boolean light=true;
		
		printarr(arr);
		
		setValueX(arr);
		
		printarr(arr);
		
		
		
		
	}

}
