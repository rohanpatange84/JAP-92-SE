package BiFunction;

import java.util.function.BiFunction;

/*
Return the sum of two numbers.

Return the largest of two numbers.

Return the smallest of two numbers.

Return the product of two numbers.

Return the difference between two numbers.

Return the average of two numbers.

Return the area of a rectangle (length and breadth).

Return the area of a triangle (base and height).

Return the quotient of two numbers.

Return the remainder of two numbers.

Return the HCF/GCD of two numbers.

Return the LCM of two numbers.

Return the concatenation of two strings.

Return the greater length of two strings.

 */

public class App {

	public static void main(String[] args) {

		BiFunction<Integer, Integer, Integer> bf1 = (x, y) -> x + y;

		System.out.println(bf1.apply(10, 20));

		System.out.println("----------------------------");

		BiFunction<Integer, Integer, Integer> bf2 = (x, y) -> (x > y) ? x : y;

		System.out.println("Large " + bf2.apply(10, 30));

		System.out.println("----------------------------");

		BiFunction<Integer, Integer, Integer> bf3 = (x, y) -> (x < y) ? x : y;

		System.out.println("Small " + bf3.apply(10, 30));

		System.out.println("----------------------------");

		BiFunction<Integer, Integer, Integer> bf4 = (x, y) -> x * y;

		System.out.println("Product " + bf4.apply(10, 30));

		System.out.println("----------------------------");

		BiFunction<Integer, Integer, Integer> bf5 = (x, y) -> (x > y) ? x - y : y - x;

		System.out.println("Difference " + bf5.apply(77, 85));

		System.out.println("-----------------------------");

		BiFunction<Double, Double, Double> bf6 = (x, y) -> (x + y) / 2;

		System.out.println("Average " + bf6.apply(77.20, 85.10));

		System.out.println("-----------------------------");

		Double length = 78.50;
		Double breath = 52.11;

		BiFunction<Double, Double, Double> bf7 = (x, y) -> x * y;

		System.out.println("Area of Rectangle " + bf7.apply(length, breath));

		System.out.println("-----------------------------");

		Double base = 45.50;
		Double height = 29.11;

		BiFunction<Double, Double, Double> bf8 = (x, y) -> x * y;

		System.out.println("Area of Triangle " + bf8.apply(base, height));

		System.out.println("-----------------------------");

		Integer num = 88;
		Integer divby = 10;

		BiFunction<Integer, Integer, Integer> bf9 = (x, y) -> x / y;

		System.out.println("Quasent " + bf9.apply(num, divby));
		System.out.println("-----------------------------");

		BiFunction<Integer, Integer, Integer> bf10 = (x, y) -> x % y;

		System.out.println("Remender " + bf10.apply(num, divby));
		System.out.println("-----------------------------");

		BiFunction<Integer, Integer, Integer> bf11 = (x, y) -> {

			Integer hcf = 0;

			for (int i = 1; i <= x && i <= y; i++) {
				if (i * x == i * y) {
					hcf = i * x;

				}
			}
			return hcf;

		};

		System.out.println("HCF " + bf11.apply(10, 20));
		System.out.println("-----------------------------");

		String s1 = "Spider ";
		String s2 = "Man";

		BiFunction<String, String, String> bf12 = (str1, str2) -> str1.concat(str2);
		System.out.println("Concate :" + bf12.apply(s1, s2));

		System.out.println("-----------------------------");
		
		BiFunction<String, String, String> bf13 = (str1, str2) -> (str1.length()>str2.length())?str1:str2;
		System.out.println("Greater string is :" + bf13.apply(s1, s2));

		System.out.println("-----------------------------");

	}

}
