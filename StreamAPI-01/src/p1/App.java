package p1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;

public class App {

	public static void main(String[] args) {

		Stream<String> s1 = Stream.of("Kalpesh", "Tushar", "Ravi", "Rutvik");

		System.out.println(s1);

		Stream<String> s2 = Stream.of("Raja");
		Stream<String> s3 = Stream.of("Rani");
		Stream<String> s4 = Stream.concat(s1, s2);

		Stream<String> s5 = Stream.empty();

		// Type Witness
		Stream<Integer> s6 = Stream.<Integer>builder().add(11).add(22).build();

		Stream<Double> s7 = Stream.generate(() -> Math.random()).limit(10);

		UnaryOperator<Integer> numbers = (n) -> n = n + 5;

		Stream<Integer> s8 = Stream.iterate(10, numbers).limit(10);

		Stream<Integer> s9 = Stream.iterate(11, n -> n += 5).limit(4);

		List<String> list = Arrays.asList("A", "B", "C");

		Stream<String> s = list.stream();

		System.out.println("------------------------");

		Stream<String> str = list.parallelStream();

		// Array ---> Stream
		String arr[] = { "A", "V", "D" };
		Stream<String> AT = Arrays.stream(arr);

		List list1 = new ArrayList();

		list1.add(11);
		list1.add(true);

		list1.add(78.20);
		list1.add("XYZ");
		
		Stream<Object> s22 = list1.stream();
		
		

	}

}