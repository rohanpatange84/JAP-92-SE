package p1;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class App01 {

	public static void main(String[] args) {

		List<Integer> list = Arrays.asList(10, 20, 30, 40, 50);

		int sum = list.stream().reduce(0, (a, b) -> a + b);

		System.out.println("Sum: " + sum);

		int mul = list.stream().reduce(1, (a, b) -> a * b);

		System.out.println("Mul: " + mul);

		int max = list.stream().reduce(Integer.MIN_VALUE, (a, b) -> a > b ? a : b);

		System.out.println("Max: " + max);

		int min = list.stream().reduce(max, (a, b) -> a < b ? a : b);

		System.out.println("Min: " + min);
		
		

		int sumEven = list.stream()
						  .filter(n -> n % 2 == 0)
						  .reduce(0, (a, b) -> a + b);

		System.out.println("SumOfEven: " + sumEven);
		
		
		

		Optional<Integer> result = list.stream().reduce((a, b) -> a + b);

		System.out.println(result.get());
		
		
		int sumSquare  = list.stream().map(n->n*n).reduce(0,Integer::sum);
		
		System.out.println("SumSquare: "+sumSquare);

	}

}
