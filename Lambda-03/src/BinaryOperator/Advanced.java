package BinaryOperator;

import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.time.LocalDate;

/*
 🔹 Advanced Level
Create a BinaryOperator<Integer> to return the GCD of two integers.

Create a BinaryOperator<LocalDate> to return the later date between two dates.

 */

import java.util.function.BinaryOperator;

public class Advanced {
	public static void main(String[] args) throws FileNotFoundException {

		Integer num1 = 18;
		Integer num2 = 12;

		BinaryOperator<Integer> bo1 = (x, y) -> {
			int commonDiv = 0;

			for (int i = 1; i <= 18 && i <= 12; i++) {
				if (x % i == 0 && y % i == 0) {
					commonDiv = i;
				}
			}
			return commonDiv;
		};

		System.out.println("gretest commom divisor " + bo1.apply(num1, num2));
		
		System.out.println("----------------------------");
		
		System.out.print("Enter Admission Date (yyyy-mm-dd): ");
		String date1 ="2002-12-12";
		String date2 ="2002-12-10";
		LocalDate ld1 = LocalDate.parse(date1);
		LocalDate ld2 = LocalDate.parse(date2);
		
//		BinaryOperator<LocalDate> bo2 = (lo1,lo2)->{
//			
//		};
		
		PrintStream ps = new PrintStream("SSS");
		
		ps.print(" igyb"+5);

	}

}
