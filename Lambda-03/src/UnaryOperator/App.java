package UnaryOperator;

import java.util.ArrayList;
import java.util.HashSet;

/*
 Create a UnaryOperator<Integer> to reverse a given number.

Create a UnaryOperator<String> to reverse a given string.

Create a UnaryOperator<Integer> to return the sum of digits of a given number.

Create a UnaryOperator<String> to remove duplicate characters from a given string.

Create a UnaryOperator<LocalDate> to return the next day of a given date.


 */

import java.util.function.UnaryOperator;

public class App {
	public static void main(String[] args) {

		UnaryOperator<Integer> uo1 = (num) -> Integer
				.valueOf(new StringBuilder(String.valueOf(num)).reverse().toString());

		System.out.println(uo1.apply(1234));

		System.out.println("---------------------------------------");

		UnaryOperator<String> uo2 = (str) -> new StringBuilder(String.valueOf(str)).reverse().toString();

		System.out.println(uo2.apply("India"));

		UnaryOperator<String> uo3 = (str) -> {

			StringBuilder sb = new StringBuilder(str);
			
			for(int i=0;i<str.length();i++) {
				for(int j=i+1;j<str.length();i++);
				if()
			}
			
			return sb.toString();

		};

		System.out.println("========================");

		System.out.println(uo3.apply("Inaaaadia"));

	}

}
