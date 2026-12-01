package BinaryOperator;

/*
 🔹 Advanced Level
Create a BinaryOperator<Integer> to return the GCD of two integers.

Create a BinaryOperator<LocalDate> to return the later date between two dates.

 */

import java.util.function.BinaryOperator;

public class Advanced {
	public static void main(String[] args) {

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
		
		System.out.println("gretest commom divisor "+bo1.apply(num1, num2));

	}

}
