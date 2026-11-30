
package BiConsumer;

import java.util.function.BiConsumer;

/*
Print the sum of two numbers.

Print the largest of two numbers.

Print whether two numbers are equal or not.

Print the multiplication table of a number up to a given limit.

Print the area of a rectangle (length and breadth).

Print the area of a triangle (base and height).

Print the concatenation of two strings.

Print the HCF/GCD of two numbers.

 */

public class App {

	public static void main(String[] args) {

		BiConsumer<Integer, Integer> bc1 = (x, y) -> {
			System.out.println("Sum is " + x + y);
		};

		bc1.accept(10, 12);

		System.out.println("----------------------------------");

		BiConsumer<Integer, Integer> bc2 = (x, y) -> {
			if (x > y)
				System.out.println(x + "is greater");
			else
				System.out.println(y + "is greater");

		};
		bc2.accept(10, 12);

		System.out.println("----------------------------------");

		BiConsumer<Integer, Integer> bc3 = (x, y) -> {
			if (x == y)
				System.out.println(x + " is equal to " + y);
			else
				System.out.println(x + " is not equal to " + y);
		};

		bc3.accept(10, 10);
		System.out.println("--------------------------------");

		Integer num = 10;
		Integer limit = 5;

		BiConsumer<Integer, Integer> bc4 = (x, y) -> {
			for (int i = 1; i <= y; i++) {
				System.out.println(x * i);
			}
		};

		bc4.accept(num, limit);

		System.out.println("--------------------------------");

		Double length = 78.20;
		Double breath = 45.30;

		BiConsumer<Double, Double> bc5 = (x, y) -> {

			System.out.println("Area of recatange is " + x * y);

		};
		bc5.accept(length, breath);
		System.out.println("----------------------");

		Double base = 30.20;
		Double height = 20.30;

		BiConsumer<Double, Double> bc6 = (x, y) -> {

			System.out.println("Area of Triangle is " + x * y);

		};
		bc6.accept(base, height);
		System.out.println("----------------------");

		String s1 = "Tony ";
		String s2 = "Starck";

		BiConsumer<String, String> bc7 = (str1, str2) -> {
			System.out.println(str1.concat(str2));
		};

		bc7.accept(s1, s2);

		System.out.println("----------------------");

	}

}
