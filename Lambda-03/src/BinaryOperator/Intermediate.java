package BinaryOperator;

/*
 🔹 Intermediate Level
Create a BinaryOperator<Integer> to return the number having the greater sum of digits.

Create a BinaryOperator<String> to return the longer string based on length.

Create a BinaryOperator<Double> to return the average of two decimal values.

 */
import java.util.function.BinaryOperator;

public class Intermediate {
	public static void main(String[] args) {

		BinaryOperator<Integer> bo1 = (x, y) -> {
			int xsum = 0;
			int ysum = 0;
			int xtemp = x;
			int ytemp = y;

			while (x > 0) {
				xsum += x % 10;
				x = x / 10;
			}
			while (y > 0) {
				ysum += y % 10;
				y = y / 10;
			}

			return (xsum > ysum) ? xtemp : ytemp;
		};

		System.out.println("greater sum of number " + bo1.apply(1234, 4567));
		System.out.println("--------------------------------------");

		BinaryOperator<String> bo2 = (str1, str2) -> (str1.length() > str2.length()) ? str1 : str2;

		System.out.println("greater string " + bo2.apply("indai", "usa"));
		System.out.println("---------------------------------");
		
		BinaryOperator<Double> bo3 =(x,y)-> (x+y)/2;
		
		System.out.println("Average "+bo3.apply(12.45, 78.54));

	}

}
