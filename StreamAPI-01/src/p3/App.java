package p3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class App {

	public static void main(String[] args) {

		List<String> friends = Arrays.asList("Rahul", "Amit", "Priya", "Sneha", "Rohit", "Neha", "Vikas", "Pooja",
				"Karan", "Anjali");

		List<String> upperCaseNames = new ArrayList<String>();

		for (String word : friends)
			upperCaseNames.add(word.toUpperCase());

		System.out.println(friends);
		System.out.println(upperCaseNames);

		System.out.println("------------------------");

		// Using Lambada
		Consumer<String> add = (s) -> upperCaseNames.add(s.toUpperCase());

		friends.forEach(add);
		friends.forEach((s) -> upperCaseNames.add(s.toUpperCase()));

		System.out.println("--------------------------------");
		
		// Function Composition
		friends.stream()
		       .map((s) -> s.toUpperCase())
		       .forEach((name) -> System.out.println(name));
		
		System.out.println("--------------------");
		friends.stream()
		       .map(String::toUpperCase)
		       .forEach(System.out::println);
		
		
		
		

	}

}