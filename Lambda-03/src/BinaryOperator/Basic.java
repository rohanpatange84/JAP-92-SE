package BinaryOperator;
/*
 🔹 Basic Level
Create a BinaryOperator<Integer> to return the sum of two integers.

Create a BinaryOperator<Double> to return the maximum of two decimal numbers.

Create a BinaryOperator<String> to concatenate two strings.

Create a BinaryOperator<Long> to return the product of two long values.

 */

import java.util.function.BinaryOperator;


public class Basic {
	public static void main(String[] args) {
		
		BinaryOperator<Integer> bo1 = (x,y)-> x+y;
		
		System.out.println("sum :"+bo1.apply(10, 15));
		System.out.println("--------------------------");
		
		BinaryOperator<Double> bo2 = (x,y)-> (x>y)?x:y;
		System.out.println("greater one :"+bo2.apply(10.20, 15.78));
		System.out.println("--------------------------");
		
		BinaryOperator<String> bo3 = (str1,str2)-> str1.concat(str2);
		System.out.println("concate string :"+bo3.apply("Rohan", "Patange"));
		System.out.println("--------------------------");
		
		BinaryOperator<Long> bo4 =(x,y)-> x*y;
		System.out.println("product :"+bo4.apply((long)10, (long)15));
		System.out.println("--------------------------");
	}

}
