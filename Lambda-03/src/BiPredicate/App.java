package BiPredicate;

import java.util.function.BiPredicate;

/*
Check whether two numbers are equal.

Check whether the first number is greater than the second number.

Check whether the first number is smaller than the second number.

Check whether both numbers are even.

Check whether both numbers are odd.

Check whether one number is divisible by another number.

Check whether two numbers are co-prime.

Check whether two strings are equal.

Check whether two strings have the same length.

Check whether two strings are anagrams.

Check whether the first string starts with the second string.

Check whether the first string ends with the second string.

Check whether a given character exists in a given string.

Check whether a number lies within a given range (minimum and maximum).

Check whether two given years are leap years.

 */
public class App {

	public static void main(String[] args) {

		BiPredicate<Integer, Integer> bp1 = (x, y) -> (x == y) ? true : false;

		System.out.println("is equal :" + bp1.test(10, 10));

		System.out.println("---------------------------");

		BiPredicate<Integer, Integer> bp2 = (x, y) -> (x > y) ? true : false;

		System.out.println("is first greater :" + bp2.test(10, 12));

		System.out.println("---------------------------");

		BiPredicate<Integer, Integer> bp3 = (x, y) -> (x < y) ? true : false;

		System.out.println("is first smaller :" + bp3.test(10, 12));

		System.out.println("---------------------------");

		BiPredicate<Integer, Integer> bp4 = (x, y) -> (x % 2 == 0 && y % 2 == 0) ? true : false;

		System.out.println("is both even :" + bp4.test(11, 12));

		System.out.println("---------------------------");

		BiPredicate<Integer, Integer> bp5 = (x, y) -> (x % 2 != 0 && y % 2 != 0) ? true : false;

		System.out.println("is both odd :" + bp5.test(17, 19));

		System.out.println("---------------------------");

		BiPredicate<Integer, Integer> bp6 = (x, y) -> (x % y == 0) ? true : false;

		System.out.println("is x is divede by z :" + bp6.test(17, 19));

		System.out.println("---------------------------");

		BiPredicate<Integer, Integer> bp7 = (x, y) -> {

			boolean light = true;

			for (int i = 2; i <= x && i <= y; i++) {
				if (x % 2 == 0 && y % 2 == 0) {
					light = false;
				}
			}

			return light;

		};

		System.out.println("is coprime num :" + bp7.test(14, 15));

		System.out.println("---------------------------");

		String s11 = "India";
		String s12 = "USA";

		BiPredicate<String, String> bp8 = (str1, str2) -> (str1.equals(str2)) ? true : false;

		System.out.println("is string equal :" + bp8.test(s11, s12));
		System.out.println("---------------------------");

		BiPredicate<String, String> bp9 = (str1, str2) -> (str1.length() == str2.length()) ? true : false;

		System.out.println("is string length equal :" + bp9.test(s11, s12));
		System.out.println("---------------------------");

		String s21 = "triangle";
		String s22 = "integral";

		BiPredicate<String, String> bp10 = (str1, str2) -> {
			
			if(str1.length()!=str2.length()) {
				return false;
			}

			for (int i = 0; i < str1.length(); i++) {
				boolean light = false;
				for (int j = 0; j < str2.length(); j++) {
					if (str1.charAt(i) == str2.charAt(j)) {
						light = true;
					}
				}
				if (!light) {
					return false;
				}
			}

			return true;
		};

		System.out.println("is strings are anagrams :" + bp10.test(s21, s22));
		System.out.println("---------------------------");
		
		String s31 = "ABCD";
		String s32 = "ABBD";
		
		BiPredicate<String, String> bp11 = (str1, str2) -> (str1.charAt(0) == str2.charAt(0)) ? true : false;

		System.out.println("is both start with same character :" + bp11.test(s31, s32));
		System.out.println("---------------------------");
		
		BiPredicate<String, String> bp12 = (str1, str2) -> (str1.charAt(str1.length()-1) == str2.charAt(str2.length()-1)) ? true : false;

		System.out.println("is both start with same character :" + bp12.test(s31, s32));
		System.out.println("---------------------------");
		
		String s41 = "Apple";
		Character ch41 = 'q';
		
		BiPredicate<String,Character> bp13 = (str,ch)->{
			
			for(int i=0;i<str.length();i++) {
				if(str.charAt(i)==ch)
					return true;
				
			}
			
			return false;
			
		};
		
		System.out.println("is character present in string :" + bp13.test(s41, ch41));
		System.out.println("---------------------------");
		
		
	}

}
