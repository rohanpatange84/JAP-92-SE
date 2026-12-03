package p1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class App {
		public static void main(String[] args) {
			List<String> friends = Arrays.asList("Rahul", "Amit", "Priya", "Sneha", "Rohit", "Neha", "Vikas", "Pooja",
					"Karan", "Anjali");

			
			List<String>startsWithN=new ArrayList<String>();
			
			for(String name:friends) {
				 if(name.startsWith("R"))
					 startsWithN.add(name);
			}
			
			System.out.println(startsWithN);
			
			Stream<String> st = friends.stream();
			
			friends.stream()
						.filter((String n)-> n.startsWith("R"))
						.forEach(System.out::println);
			
			friends.stream()
			.map(nam -> nam.toUpperCase())
			.filter((String n)-> n.startsWith("R"))
			.forEach(System.out::println);

			friends.stream()
			.map(String::toUpperCase)
			.filter((String n)-> n.startsWith("R"))
			.forEach(System.out::println);
			
			List<String> list1 = friends.stream()
					.map(String::toUpperCase)
					.filter((String n)-> n.startsWith("R"))
					.collect(Collectors.toList()); 
					
			
			
		}
}
